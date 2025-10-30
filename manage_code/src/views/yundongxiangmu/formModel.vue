<template>
  <div>
    <el-dialog
      modal-class="edit_form_modal"
      class="edit_form"
      v-model="formVisible"
      :title="formTitle"
      width="50%"
      destroy-on-close
      :fullscreen="false"
    >
      <el-form
        class="formModel_form"
        ref="formRef"
        :model="form"
        :rules="rules"
      >
        <el-row>
          <el-col :span="24">
            <el-form-item label="项目名称" prop="xiangmumingcheng">
              <el-input
                class="list_inp"
                v-model="form.xiangmumingcheng"
                placeholder="项目名称"
                type="text"
                :readonly="
                  !isAdd || disabledForm.xiangmumingcheng ? true : false
                "
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="项目类型" prop="xiangmuleixing">
              <el-select
                class="list_sel"
                :disabled="!isAdd || disabledForm.xiangmuleixing ? true : false"
                v-model="form.xiangmuleixing"
                placeholder="请选择项目类型"
              >
                <el-option
                  v-for="(item, index) in xiangmuleixingLists"
                  :label="item"
                  :value="item"
                >
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="新增时间" prop="xinzengshijian">
              <el-date-picker
                class="list_date"
                v-model="form.xinzengshijian"
                format="YYYY-MM-DD HH:mm:ss"
                value-format="YYYY-MM-DD HH:mm:ss"
                type="datetime"
                :readonly="!isAdd || disabledForm.xinzengshijian ? true : false"
                placeholder="请选择新增时间"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="难度等级" prop="nandudengji">
              <el-select
                class="list_sel"
                :disabled="!isAdd || disabledForm.nandudengji ? true : false"
                v-model="form.nandudengji"
                placeholder="请选择难度等级"
              >
                <el-option
                  v-for="(item, index) in nandudengjiLists"
                  :label="item"
                  :value="item"
                >
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="训练地点" prop="xunliandidian">
              <el-input
                class="list_inp"
                v-model="form.xunliandidian"
                placeholder="训练地点"
                type="text"
                :readonly="!isAdd || disabledForm.xunliandidian ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item prop="fengmian" label="封面">
              <uploads
                :disabled="!isAdd || disabledForm.fengmian ? true : false"
                action="file/upload"
                tip="请上传封面"
                style="width: 100%; text-align: left"
                :fileUrls="form.fengmian ? form.fengmian : ''"
                @change="fengmianUploadSuccess"
              >
              </uploads>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="详情" prop="xiangqing">
              <editor
                :value="form.xiangqing"
                placeholder="请输入详情"
                :readonly="!isAdd || disabledForm.xiangqing ? true : false"
                class="list_editor"
                @change="(e) => editorChange(e, 'xiangqing')"
              ></editor>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer v-if="isAdd || type == 'logistics' || type == 'reply'">
        <span class="formModel_btn_box">
          <el-button class="cancel_btn" @click="closeClick">取消</el-button>
          <el-button class="confirm_btn" type="primary" @click="save">
            提交
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import {
  reactive,
  ref,
  getCurrentInstance,
  nextTick,
  computed,
  defineEmits,
} from 'vue'
import { useStore } from 'vuex'
const store = useStore()
const user = computed(() => store.getters['user/session'])
const context = getCurrentInstance()?.appContext.config.globalProperties
const emit = defineEmits(['formModelChange'])
//基础信息
const tableName = 'yundongxiangmu'
const formName = '运动项目'
//基础信息
//form表单
const form = ref({})
const disabledForm = ref({
  xiangmumingcheng: false,
  xiangmuleixing: false,
  xinzengshijian: false,
  nandudengji: false,
  xunliandidian: false,
  xiangqing: false,
  storeupNumber: false,
  discussNumber: false,
  clicktime: false,
  fengmian: false,
})
const formVisible = ref(false)
const isAdd = ref(false)
const formTitle = ref('')

const rules = ref({
  xiangmumingcheng: [{ required: true, message: '请输入', trigger: 'blur' }],
  xiangmuleixing: [{ required: true, message: '请输入', trigger: 'blur' }],
  xinzengshijian: [],
  nandudengji: [],
  xunliandidian: [],
  xiangqing: [],
  storeupNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
  discussNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
  clicktime: [],
  fengmian: [],
})
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')
//项目类型列表
const xiangmuleixingLists = ref([])
//难度等级列表
const nandudengjiLists = ref([])
//封面上传回调
const fengmianUploadSuccess = (e) => {
  form.value.fengmian = e
}

//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//重置
const resetForm = () => {
  form.value = {
    xiangmumingcheng: '',
    xiangmuleixing: '',
    xinzengshijian: '',
    nandudengji: '',
    xunliandidian: '',
    xiangqing: '',
    clicktime: '',
    fengmian: '',
  }
}
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.xiangqing = res.data.data.xiangqing
        ? res.data.data.xiangqing.replace(
            reg,
            '../../../elderlyHealthManage/file'
          )
        : ''
      form.value = res.data.data
      formVisible.value = true
    })
}
const crossRow = ref('')
const crossTable = ref('')
const crossTips = ref('')
const crossColumnName = ref('')
const crossColumnValue = ref('')
//初始化
const init = (
  formId = null,
  formType = 'add',
  formNames = '',
  row = null,
  table = null,
  statusColumnName = null,
  tips = null,
  statusColumnValue = null
) => {
  resetForm()
  form.value.xinzengshijian = context?.$toolUtil.getCurDateTime()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
    formTitle.value = '新增' + formName
    formVisible.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    formTitle.value = '查看' + formName
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    formTitle.value = '修改' + formName
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    formTitle.value = formNames
    // getInfo()
    for (let x in row) {
      if (x == 'xiangmumingcheng') {
        form.value.xiangmumingcheng = row[x]
        disabledForm.value.xiangmumingcheng = true
        continue
      }
      if (x == 'xiangmuleixing') {
        form.value.xiangmuleixing = row[x]
        disabledForm.value.xiangmuleixing = true
        continue
      }
      if (x == 'xinzengshijian') {
        form.value.xinzengshijian = row[x]
        disabledForm.value.xinzengshijian = true
        continue
      }
      if (x == 'nandudengji') {
        form.value.nandudengji = row[x]
        disabledForm.value.nandudengji = true
        continue
      }
      if (x == 'xunliandidian') {
        form.value.xunliandidian = row[x]
        disabledForm.value.xunliandidian = true
        continue
      }
      if (x == 'xiangqing') {
        form.value.xiangqing = row[x]
        disabledForm.value.xiangqing = true
        continue
      }
      if (x == 'storeupNumber') {
        form.value.storeupNumber = row[x]
        disabledForm.value.storeupNumber = true
        continue
      }
      if (x == 'discussNumber') {
        form.value.discussNumber = row[x]
        disabledForm.value.discussNumber = true
        continue
      }
      if (x == 'clicktime') {
        form.value.clicktime = row[x]
        disabledForm.value.clicktime = true
        continue
      }
      if (x == 'fengmian') {
        form.value.fengmian = row[x]
        disabledForm.value.fengmian = true
        continue
      }
    }
    if (row) {
      crossRow.value = row
    }
    if (table) {
      crossTable.value = table
    }
    if (tips) {
      crossTips.value = tips
    }
    if (statusColumnName) {
      crossColumnName.value = statusColumnName
    }
    if (statusColumnValue) {
      crossColumnValue.value = statusColumnValue
    }
    formVisible.value = true
  }

  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
    })
  context
    ?.$http({
      url: `option/xiangmuleixing/xiangmuleixing`,
      method: 'get',
    })
    .then((res) => {
      xiangmuleixingLists.value = res.data.data
    })
  nandudengjiLists.value = '低,中,高'.split(',')
}
//初始化
//声明父级调用
defineExpose({
  init,
})
//关闭
const closeClick = () => {
  formVisible.value = false
}
//富文本
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = async () => {
  if (form.value.fengmian != null) {
    form.value.fengmian = form.value.fengmian.replace(
      new RegExp(context?.$config.url, 'g'),
      ''
    )
  }
  var table = crossTable.value
  var objcross = JSON.parse(JSON.stringify(crossRow.value))
  let crossUserId = ''
  let crossRefId = ''
  let crossOptNum = ''
  if (type.value == 'cross') {
    if (crossColumnName.value != '') {
      if (!crossColumnName.value.startsWith('[')) {
        for (let o in objcross) {
          if (o == crossColumnName.value) {
            objcross[o] = crossColumnValue.value
          }
        }
        //修改跨表数据
        changeCrossData(objcross)
      } else {
        crossUserId = user.value.id
        crossRefId = objcross['id']
        crossOptNum = crossColumnName.value.replace(/\[/, '').replace(/\]/, '')
      }
    }
  }
  formRef.value.validate((valid) => {
    if (valid) {
      if (crossUserId && crossRefId) {
        form.value.crossuserid = crossUserId
        form.value.crossrefid = crossRefId
        let params = {
          page: 1,
          limit: 1000,
          crossuserid: form.value.crossuserid,
          crossrefid: form.value.crossrefid,
        }
        context
          ?.$http({
            url: `${tableName}/page`,
            method: 'get',
            params: params,
          })
          .then((res) => {
            if (res.data.data.total >= crossOptNum) {
              context?.$toolUtil.message(`${crossTips.value}`, 'error')
              return false
            } else {
              context
                ?.$http({
                  url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
                  method: 'post',
                  data: form.value,
                })
                .then(async (res) => {
                  emit('formModelChange')
                  context?.$toolUtil.message(`操作成功`, 'success')
                  formVisible.value = false
                })
            }
          })
      } else {
        context
          ?.$http({
            url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
            method: 'post',
            data: form.value,
          })
          .then(async (res) => {
            emit('formModelChange')
            context?.$toolUtil.message(`操作成功`, 'success')
            formVisible.value = false
          })
      }
    } else {
      context.$message.error('请完善信息')
    }
  })
}
//修改跨表数据
const changeCrossData = async (row) => {
  if (type.value == 'cross') {
    await context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: row,
      })
      .then((res) => {})
  }
}
</script>
<style lang="scss" scoped>
// 表单
.formModel_form {
  // form item
  :deep(.el-form-item) {
    //label
    .el-form-item__label {
    }
    // 内容盒子
    .el-form-item__content {
      // 输入框
      .list_inp {
      }
      //日期选择器
      .list_date {
      }
      // 下拉框
      .list_sel {
        //去掉默认样式
        .select-trigger {
          height: 100%;
          .el-input {
            height: 100%;
          }
        }
      }
      // 富文本
      .list_editor {
      }
      //图片上传样式
      .el-upload-list {
        //提示语
        .el-upload__tip {
        }
        //外部盒子
        .el-upload--picture-card {
          //图标
          .el-icon {
          }
        }
        .el-upload-list__item {
        }
      }
    }
  }
}
// 按钮盒子
.formModel_btn_box {
  .cancel_btn {
  }
  .cancel_btn:hover {
  }

  .confirm_btn {
  }
  .confirm_btn:hover {
  }
}
</style>
