// pages/edit/edit.js

const {
detail,
option,
update,
add,
list,
follow,
faceMatch,
session,
rubbish,
levelOption,
baiduIdentify
} = require("../../api/index.js")

const des = require('../../utils/des.js')
const utils = require("../../utils/index.js")

Page({

/**
* 页面的初始数据
*/data: {
imgIcon: "../../static/upload.png",
editStatus: false,
baseURL:'',
sessionReadArr:[],
detailList: null,
id: "",
cross:"",
ruleForm:{},
userid:getApp().globalData.userInfo.id,
userInfo:getApp().globalData.userInfo,
ro:{
},
xiangmumingcheng:"",
  xiangmuleixingIndex: 0,
  xiangmuleixingList: [],
xinzengshijian:"请选择时间",
showxinzengshijian:false,
  nandudengjiList:"低,中,高".split(','),
  nandudengjiIndex:0,
xunliandidian:"",
xiangqing:"",
storeupNumber:0,
discussNumber:0,
fengmian:"",
},

/**
* 生命周期函数--监听页面加载
*/
async onLoad(options) {
let userid
if (options?.id) {
this.setData({
editStatus: true
})

}
let nowTable = wx.getStorageSync("nowTable");
const res = await session(nowTable)
if(res.data.code==0){
getApp().globalData.userInfo=res?.data
userid = res?.data.id
this.setData({
userid
})

}
let baseURL =wx.getStorageSync('baseURL') + '/'
const id = getApp().globalData.detailId
this.setData({
refid:id,
baseURL
})
//人脸识别
const xiangmuleixingres = await option('xiangmuleixing/xiangmuleixing')
xiangmuleixingres.data.unshift('请选择项目类型')
this.setData({
xiangmuleixingList: xiangmuleixingres.data
})
 let nandudengjiList="低,中,高".split(',');
 let nandudengjiIndex=0;
 this.setData({
   nandudengjiList,
   nandudengjiIndex
 })

//下 == "下" ${column.refTable} && ${column.refColumn}
let  ro=this.data.ro
if(options?.cross){
var obj = wx.getStorageSync('crossObj');
let refobjempty={}
for (var o in obj){
if(o=='xiangmumingcheng'){
    refobjempty["xiangmumingcheng"]=obj[o]
ro.xiangmumingcheng = true;
continue;
}else{
}

if(o=='xiangmuleixing'){
    refobjempty["xiangmuleixing"]=obj[o]
ro.xiangmuleixing = true;
continue;
}else{
}

if(o=='xinzengshijian'){
    refobjempty["xinzengshijian"]=obj[o]
ro.xinzengshijian = true;
continue;
}else{
}

if(o=='nandudengji'){
    refobjempty["nandudengji"]=obj[o]
ro.nandudengji = true;
continue;
}else{
}

if(o=='xunliandidian'){
    refobjempty["xunliandidian"]=obj[o]
ro.xunliandidian = true;
continue;
}else{
}

if(o=='xiangqing'){
 getApp().globalData.editorContent=obj[o]

ro.xiangqing = true;
continue;
}else{
}

if(o=='storeupNumber'){
    refobjempty["storeupNumber"]=obj[o]
ro.storeupNumber = true;
continue;
}else{
}

if(o=='discussNumber'){
    refobjempty["discussNumber"]=obj[o]
ro.discussNumber = true;
continue;
}else{
}

if(o=='clicktime'){
    refobjempty["clicktime"]=obj[o]
ro.clicktime = true;
continue;
}else{
}

if(o=='fengmian'){
 refobjempty['fengmian']=obj[o];
 refobjempty['fengmianPath']=baseURL+ obj[o].split(",")[0];
ro.fengmian = true;
continue;
}else{
}

}

let  statusColumnName=wx.getStorageSync('statusColumnName');
statusColumnName=statusColumnName.replace('[',"").replace(']',"");
this.setData({
ro,
cross:options?.cross,
statusColumnName
})
this.setData(refobjempty)
}
if(id){
// 如果上一级页面传递了id，获取改id数据信息
const data=getApp().globalData.detailList;
let dataEmpty={};
xiangmuleixingres.data.map((item, index) => {
if (item == data.xiangmuleixing) {
 this.setData({
xiangmuleixingIndex: index,
xiangmuleixing: item
 })
}else if (this.data.xiangmuleixingList.length == 1) {
this.setData({
xiangmuleixingIndex: 0,
xiangmuleixing: v
 })
}
})
const  def_4= 0  ;
this.data.nandudengjiList.map((v, index) => {
if (v == data.nandudengji|| (v == def_4 && def_4 !=null)) {
 this.setData({
   nandudengjiIndex: index,
   nandudengji: v,
 })
}else if (this.data.nandudengjiList.length == 1) {
 this.setData({
   nandudengjiIndex: 0,
   nandudengji: v,
 })
}
})
for (var o in data){
if(o=='xiangmumingcheng') {
 if(!this.data.xiangmumingcheng){
  dataEmpty["xiangmumingcheng"] = data[o]
 }
}
if(o=='xiangmuleixing') {
 if(!this.data.xiangmuleixing){
  dataEmpty["xiangmuleixing"] = data[o]
 }
}
if(o=='xinzengshijian') {
 if(!this.data.xinzengshijian){
  dataEmpty["xinzengshijian"] = data[o]
 }
}
if(o=='nandudengji') {
 if(!this.data.nandudengji){
  dataEmpty["nandudengji"] = data[o]
 }
}
if(o=='xunliandidian') {
 if(!this.data.xunliandidian){
  dataEmpty["xunliandidian"] = data[o]
 }
}
if(o=='xiangqing') {
getApp().globalData.editorContent = data[o];
}
if(o=='storeupNumber') {
 if(!this.data.storeupNumber){
  dataEmpty["storeupNumber"] = data[o]
 }
}
if(o=='discussNumber') {
 if(!this.data.discussNumber){
  dataEmpty["discussNumber"] = data[o]
 }
}
if(o=='clicktime') {
 if(!this.data.clicktime){
  dataEmpty["clicktime"] = data[o]
 }
}
if(o=='fengmian') {
dataEmpty['fengmian'] = data[o];
dataEmpty['fengmianPath'] = baseURL + data[o].split(",")[0];
}
}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
 xinzengshijian:utils.getCurrentDate("yMDhms"),
 clicktime:utils.getCurrentDate("yMDhms"),
 fengmian:data?.fengmian?.split(',')[0],
 fengmianPath:baseURL+data?.fengmian?.split(',')[0],
}
this.data.editStatus? getApp().globalData.editorContent=data.xiangqing:""
this.setData(objtemp);

this.setData(dataEmpty)
}else {
this.setData({
})
}
// ss读取
let sessionReadArr=[]
this.setData({
cross:options?.cross,
ro,
id,
})

if (wx.getStorageSync('raffleType') ) {
 wx.removeStorageSync('raffleType')
 setTimeout(() => {
  this.submit()
 }, 300)
}



this.setData({
xinzengshijian:utils.getCurrentDate("yMDhms")
})








},
getUUID () {
return new Date().getTime();
},
onUnload: function () {
getApp().globalData.editorContent = ''
},
onShow() {
},
 commentScore(e){
 if(this.data?.commentScore){
  this.setData({
   commentScore:e.detail
  })
 }
 },






//xiangmuleixing, 0
// 下拉变化
xiangmuleixingChange(e) {
this.setData({
 xiangmuleixingIndex:   e.detail.value,
 xiangmuleixing :this.data.xiangmuleixingList[e.detail.value]
})
},

//nandudengji, 0
// 下拉变化
nandudengjiChange(e) {
this.setData({
 nandudengjiIndex:   e.detail.value,
 nandudengji :this.data.nandudengjiList[e.detail.value]
})
},

















 onxinzengshijianTap(){
this.setData({
showxinzengshijian: true,
})
let c = this.data;
},
xinzengshijianTap(e) {
this.setData({
xinzengshijian: e.detail.data
})

let c = this.data;
},



























 onclicktimeTap(){
this.setData({
showclicktime: true,
})
let c = this.data;
},
clicktimeTap(e) {
this.setData({
clicktime: e.detail.data
})

let c = this.data;
},
uploadfengmian() {
wx.chooseImage({
count: 1,
sizeType: ['compressed'],
sourceType: ['album', 'camera'],
success: async (res) => {
const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
this.setData({
 fengmianPath: tempFilePaths[0]
})
let _this = this;
// 上传网络图片
const baseURL = wx.getStorageSync('baseURL')
wx.uploadFile({
url: `${baseURL}/file/upload`,
filePath: res.tempFilePaths[0],
name: 'file',
header: {
 'Token': wx.getStorageSync('token')
},
success: (uploadFileRes) => {
 let result = JSON.parse(uploadFileRes.data);
// result.file是上传成功为网络图片的名称
 if (result.code == 0) {
  this.setData({
    fengmian: 'file/' + result.file
  })
 } else {
  wx.showToast({
   title: result.msg,
   icon: 'none',
   duration: 2000
  });
 }
}
})

this.setData({
face: tempFilePaths[0]
});

}
})
},






async submit() {
let that = this
var query = wx.createSelectorQuery();

if(this.data.xinzengshijian?.includes("请选择") || this.data.xinzengshijian==""){
wx.showToast({
icon: "none",
title: `新增时间不能为空`,
})
return
}
if(this.data.clicktime?.includes("请选择") || this.data.clicktime==""){
wx.showToast({
icon: "none",
title: `最近点击时间不能为空`,
})
return
}

const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
xiangmumingcheng: this.data.xiangmumingcheng,
xiangmuleixing:this.data.xiangmuleixingList[this.data.xiangmuleixingIndex]?this.data.xiangmuleixingList[this.data.xiangmuleixingIndex]:'',
xinzengshijian: this.data.xinzengshijian,
nandudengji:this.data.nandudengjiList[this.data.nandudengjiIndex]?this.data.nandudengjiList[this.data.nandudengjiIndex]:'',
xunliandidian: this.data.xunliandidian,
xiangqing: getApp().globalData.editorContent,
storeupNumber: this.data.storeupNumber,
discussNumber: this.data.discussNumber,
fengmian:this.data.fengmian?.replace(regex, ""),
}
const detailId= getApp().globalData.detailId
const tableName= `yundongxiangmu`
//跨表计算判断
var obj2;
var  ruleForm=obj
obj2 = ruleForm
this.data.refid==""? ruleForm['refid']= getApp().globalData.detailId:""
ruleForm['userid']=getApp().globalData.userInfo.id;
var userInfo=getApp().globalData.userInfo
const sessionReadArr=this.data.sessionReadArr
const phonePattern = /^\(?\d{3}\)?[-.\s]?\d{3}[-.\s]?\d{4}$/;
const mobilePattern = /^(?:\+?86)?1[3-9]\d{9}$/;
const emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
const idPattern = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[1-2]\d|3[0-1])\d{3}[\dxX]$/;
const urlPattern = /^(http|https):\/\/[\w\-]+(\.[\w\-]+)+[/#?]?.*$/;
 if(!this.data.xiangmumingcheng ){
  wx.showToast({
   icon: "none",
   title: `项目名称不能为空`,
  })
  return
 }





 if(!this.data.xiangmuleixing ){
  wx.showToast({
   icon: "none",
   title: `项目类型不能为空`,
  })
  return
 }





















let xiangqing=  getApp().globalData.editorContent
ruleForm['xiangqing']=getApp().globalData.editorContent
if(xiangqing==='' ){
wx.showToast({
icon: "none",
title: `详情不能为空`,
})
return
}

const valuestoreupNumber = this.data.storeupNumber;
const isIntegerstoreupNumber = /^[-+]?\d+$/.test(valuestoreupNumber);
if(!isIntegerstoreupNumber && this.data.storeupNumber){
wx.showToast({
icon: "none",
title: `收藏数应输入整数`,
})
return
}





const valuediscussNumber = this.data.discussNumber;
const isIntegerdiscussNumber = /^[-+]?\d+$/.test(valuediscussNumber);
if(!isIntegerdiscussNumber && this.data.discussNumber){
wx.showToast({
icon: "none",
title: `评论数应输入整数`,
})
return
}













//更新跨表属性
var crossuserid;
var crossrefid;
var crossoptnum;
if(this.data.cross) {
wx.setStorageSync('crossCleanType', true);
var statusColumnName = wx.getStorageSync('statusColumnName');
var statusColumnValue = wx.getStorageSync('statusColumnValue');
if (statusColumnName != '') {
obj2 = wx.getStorageSync('crossObj');
if (!statusColumnName.startsWith("[")) {
for (var o in obj2) {
if (statusColumnName==o){
obj2[o] = statusColumnValue;
}

}
var table = wx.getStorageSync('crossTable');

await update(table, obj2)
} else {

crossuserid =getApp().globalData.userInfo.id
crossrefid =  this.data.id
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.replace(/\[/, "").replace(/\]/, "");
}
}
}
 ruleForm?.shhf?ruleForm.shhf=this.data.shhf:''
if(crossrefid && crossuserid) {
ruleForm['crossuserid'] =getApp().globalData.userInfo.id;
ruleForm['crossrefid'] =obj2.id;
this.setData({
ruleForm
})
let params = {
page: 1,
limit: 10,
crossuserid: crossuserid,
crossrefid: crossrefid,
}
const tips = wx.getStorageSync('tips')
let corssRes = await list(`yundongxiangmu`, params)
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.match(/\d+/g);
if (corssRes?.data?.total >= parseInt(crossoptnum)) {
wx.showToast({
icon: "none",
title: tips,
})
wx.removeStorageSync('crossCleanType');
return ;
}
else {
//跨表计算
if (ruleForm.id ) {
await update(`yundongxiangmu`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`yundongxiangmu`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`yundongxiangmu`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`yundongxiangmu`, ruleForm)
}
}
getApp().globalData.editorContent=''
wx.showToast({
title: '提交成功',
icon: "none"
})
const preId = getApp().globalData.detailId

if(table){
let res = await detail(table, preId)
if(res.code==0){
getApp().globalData.detailList = res.data
}

}
wx.navigateBack({
delta: 1,
complete: () => {
// 触发事件通知，传递需要更新的数据
const pages = getCurrentPages();
if (pages.length >= 1) {
const prePage = pages[pages.length - 1];
prePage.onLoad(); //
}
}
})

},
onHide() {

},


/**
* 生命周期函数--监听页面卸载
*/
onUnload() {

},


/**
* 页面相关事件处理函数--监听用户下拉动作
*/
onPullDownRefresh() {

},

/**
* 页面上拉触底事件的处理函数
*/
onReachBottom() {

},

/**
* 用户点击右上角分享
*/
onShareAppMessage() {

}
})