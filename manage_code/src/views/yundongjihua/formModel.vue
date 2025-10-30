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
            <el-form-item label="运动名称" prop="yundongmingcheng">
              <el-input
                class="list_inp"
                v-model="form.yundongmingcheng"
                placeholder="运动名称"
                type="text"
                :readonly="
                  !isAdd || disabledForm.yundongmingcheng ? true : false
                "
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="运动时长" prop="yundongshizhang">
              <el-input
                class="list_inp"
                v-model="form.yundongshizhang"
                placeholder="运动时长"
                type="text"
                :readonly="
                  !isAdd || disabledForm.yundongshizhang ? true : false
                "
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="运动目标" prop="yundongmubiao">
              <el-input
                class="list_inp"
                v-model="form.yundongmubiao"
                placeholder="运动目标"
                type="text"
                :readonly="!isAdd || disabledForm.yundongmubiao ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="运动强度" prop="yundongqiangdu">
              <el-input
                class="list_inp"
                v-model="form.yundongqiangdu"
                placeholder="运动强度"
                type="text"
                :readonly="!isAdd || disabledForm.yundongqiangdu ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="体重" prop="tizhong">
              <el-input
                class="list_inp"
                v-model="form.tizhong"
                placeholder="体重"
                type="text"
                :readonly="!isAdd || disabledForm.tizhong ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="身高" prop="shengao">
              <el-input
                class="list_inp"
                v-model="form.shengao"
                placeholder="身高"
                type="text"
                :readonly="!isAdd || disabledForm.shengao ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="用户名" prop="yonghuming">
              <el-input
                class="list_inp"
                v-model="form.yonghuming"
                placeholder="用户名"
                type="text"
                :readonly="!isAdd || disabledForm.yonghuming ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="用户姓名" prop="yonghuxingming">
              <el-input
                class="list_inp"
                v-model="form.yonghuxingming"
                placeholder="用户姓名"
                type="text"
                :readonly="!isAdd || disabledForm.yonghuxingming ? true : false"
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="制定时间" prop="zhidingshijian">
              <el-date-picker
                class="list_date"
                v-model="form.zhidingshijian"
                format="YYYY-MM-DD HH:mm:ss"
                value-format="YYYY-MM-DD HH:mm:ss"
                type="datetime"
                :readonly="!isAdd || disabledForm.zhidingshijian ? true : false"
                placeholder="请选择制定时间"
              />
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
const tableName = 'yundongjihua'
const formName = '运动计划'
//基础信息
//form表单
const form = ref({})
const disabledForm = ref({
  yundongmingcheng: false,
  yundongshizhang: false,
  yundongmubiao: false,
  yundongqiangdu: false,
  tizhong: false,
  xiangqing: false,
  shengao: false,
  yonghuming: false,
  yonghuxingming: false,
  zhidingshijian: false,
})
const formVisible = ref(false)
const isAdd = ref(false)
const formTitle = ref('')

const rules = ref({
  yundongmingcheng: [],
  yundongshizhang: [],
  yundongmubiao: [],
  yundongqiangdu: [],
  tizhong: [],
  xiangqing: [],
  shengao: [],
  yonghuming: [],
  yonghuxingming: [],
  zhidingshijian: [],
})
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')

//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//重置
const resetForm = () => {
  form.value = {
    yundongmingcheng: '',
    yundongshizhang: '',
    yundongmubiao: '',
    yundongqiangdu: '',
    tizhong: '',
    xiangqing: '',
    shengao: '',
    yonghuming: '',
    yonghuxingming: '',
    zhidingshijian: '',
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
  form.value.zhidingshijian = context?.$toolUtil.getCurDateTime()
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
      if (x == 'yundongmingcheng') {
        form.value.yundongmingcheng = row[x]
        disabledForm.value.yundongmingcheng = true
        continue
      }
      if (x == 'yundongshizhang') {
        form.value.yundongshizhang = row[x]
        disabledForm.value.yundongshizhang = true
        continue
      }
      if (x == 'yundongmubiao') {
        form.value.yundongmubiao = row[x]
        disabledForm.value.yundongmubiao = true
        continue
      }
      if (x == 'yundongqiangdu') {
        form.value.yundongqiangdu = row[x]
        disabledForm.value.yundongqiangdu = true
        continue
      }
      if (x == 'tizhong') {
        form.value.tizhong = row[x]
        disabledForm.value.tizhong = true
        continue
      }
      if (x == 'xiangqing') {
        form.value.xiangqing = row[x]
        disabledForm.value.xiangqing = true
        continue
      }
      if (x == 'shengao') {
        form.value.shengao = row[x]
        disabledForm.value.shengao = true
        continue
      }
      if (x == 'yonghuming') {
        form.value.yonghuming = row[x]
        disabledForm.value.yonghuming = true
        continue
      }
      if (x == 'yonghuxingming') {
        form.value.yonghuxingming = row[x]
        disabledForm.value.yonghuxingming = true
        continue
      }
      if (x == 'zhidingshijian') {
        form.value.zhidingshijian = row[x]
        disabledForm.value.zhidingshijian = true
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
      if (
        json.hasOwnProperty('yonghuming') &&
        context?.$toolUtil.storageGet('role') != '管理员'
      ) {
        form.value.yonghuming = json.yonghuming
        disabledForm.value.yonghuming = true
      }
      if (
        json.hasOwnProperty('yonghuxingming') &&
        context?.$toolUtil.storageGet('role') != '管理员'
      ) {
        form.value.yonghuxingming = json.yonghuxingming
        disabledForm.value.yonghuxingming = true
      }
    })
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
      // 富文本
      .list_editor {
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
