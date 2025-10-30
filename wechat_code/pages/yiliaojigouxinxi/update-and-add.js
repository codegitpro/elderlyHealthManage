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
yiyuanmingcheng:"",
yiliaoxiangmu:"",
  leixingIndex: 0,
  leixingList: [],
zhaopian:"",
feiyong:0,
xiangmujianjie:"",
xiangmuxiangqing:"",
storeupNumber:0,
discussNumber:0,
xiangmujianjie:"",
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
const leixingres = await option('leixing/leixing')
leixingres.data.unshift('请选择类型')
this.setData({
leixingList: leixingres.data
})
let  ro=this.data.ro
if(options?.cross){
var obj = wx.getStorageSync('crossObj');
let refobjempty={}
for (var o in obj){
if(o=='yiyuanmingcheng'){
    refobjempty["yiyuanmingcheng"]=obj[o]
ro.yiyuanmingcheng = true;
continue;
}else{
}

if(o=='yiliaoxiangmu'){
    refobjempty["yiliaoxiangmu"]=obj[o]
ro.yiliaoxiangmu = true;
continue;
}else{
}

if(o=='leixing'){
    refobjempty["leixing"]=obj[o]
ro.leixing = true;
continue;
}else{
}

if(o=='zhaopian'){
 refobjempty['zhaopian']=obj[o];
 refobjempty['zhaopianPath']=baseURL+ obj[o].split(",")[0];
ro.zhaopian = true;
continue;
}else{
}

if(o=='feiyong'){
    refobjempty["feiyong"]=obj[o]
ro.feiyong = true;
continue;
}else{
}

if(o=='xiangmujianjie'){
    refobjempty["xiangmujianjie"]=obj[o]
ro.xiangmujianjie = true;
continue;
}else{
}

if(o=='xiangmuxiangqing'){
 getApp().globalData.editorContent=obj[o]

ro.xiangmuxiangqing = true;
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
leixingres.data.map((item, index) => {
if (item == data.leixing) {
 this.setData({
leixingIndex: index,
leixing: item
 })
}else if (this.data.leixingList.length == 1) {
this.setData({
leixingIndex: 0,
leixing: v
 })
}
})
for (var o in data){
if(o=='yiyuanmingcheng') {
 if(!this.data.yiyuanmingcheng){
  dataEmpty["yiyuanmingcheng"] = data[o]
 }
}
if(o=='yiliaoxiangmu') {
 if(!this.data.yiliaoxiangmu){
  dataEmpty["yiliaoxiangmu"] = data[o]
 }
}
if(o=='leixing') {
 if(!this.data.leixing){
  dataEmpty["leixing"] = data[o]
 }
}
if(o=='zhaopian') {
dataEmpty['zhaopian'] = data[o];
dataEmpty['zhaopianPath'] = baseURL + data[o].split(",")[0];
}
if(o=='feiyong') {
 if(!this.data.feiyong){
  dataEmpty["feiyong"] = data[o]
 }
}
if(o=='xiangmujianjie') {
 if(!this.data.xiangmujianjie){
  dataEmpty["xiangmujianjie"] = data[o]
 }
}
if(o=='xiangmuxiangqing') {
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
}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
 zhaopian:data?.zhaopian?.split(',')[0],
 zhaopianPath:baseURL+data?.zhaopian?.split(',')[0],
}
this.data.editStatus? getApp().globalData.editorContent=data.xiangmuxiangqing:""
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









},
getUUID () {
return new Date().getTime();
},
onUnload: function () {
getApp().globalData.editorContent = ''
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






//leixing, 0
// 下拉变化
leixingChange(e) {
this.setData({
 leixingIndex:   e.detail.value,
 leixing :this.data.leixingList[e.detail.value]
})
},














uploadzhaopian() {
wx.chooseImage({
count: 1,
sizeType: ['compressed'],
sourceType: ['album', 'camera'],
success: async (res) => {
const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
this.setData({
 zhaopianPath: tempFilePaths[0]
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
    zhaopian: 'file/' + result.file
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








xiangmujianjieInput(e){
this.setData({
xiangmujianjie: e.detail.value // 每次输入变化时更新文本框的值
});},




xiangmujianjieInput(e) {
this.setData({
xiangmujianjie: e.detail.value // 每次输入变化时更新文本框的值
});
},














async submit() {
let that = this
var query = wx.createSelectorQuery();

// 在 Page 中的某个方法中调用
query.select('#xiangmujianjie').boundingClientRect();
query.exec(function (res) {
//res就是 所有标签为v1的元素的信息 的数组
that.setData({
xiangmujianjie: res[0]?.dataset?.info
})
})

const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
yiyuanmingcheng: this.data.yiyuanmingcheng,
yiliaoxiangmu: this.data.yiliaoxiangmu,
leixing:this.data.leixingList[this.data.leixingIndex]?this.data.leixingList[this.data.leixingIndex]:'',
zhaopian:this.data.zhaopian?.replace(regex, ""),
feiyong: this.data.feiyong,
xiangmujianjie: this.data.xiangmujianjie,
xiangmuxiangqing: getApp().globalData.editorContent,
storeupNumber: this.data.storeupNumber,
discussNumber: this.data.discussNumber,
 xiangmujianjie:getApp().globalData.editorContent,
}
const detailId= getApp().globalData.detailId
const tableName= `yiliaojigouxinxi`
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
















const valuefeiyong = this.data.feiyong;
if(isNaN(valuefeiyong)  && this.data.feiyong){
wx.showToast({
icon: "none",
title: `费用应输入数字`,
})
return
}

if(this.data.feiyong==0){
wx.showToast({
icon: "none",
title: `费用不能为零`,
})
return
}














let xiangmuxiangqing=  getApp().globalData.editorContent
ruleForm['xiangmuxiangqing']=getApp().globalData.editorContent
if(xiangmuxiangqing==='' ){
wx.showToast({
icon: "none",
title: `项目详情不能为空`,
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
let corssRes = await list(`yiliaojigouxinxi`, params)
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
await update(`yiliaojigouxinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`yiliaojigouxinxi`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`yiliaojigouxinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`yiliaojigouxinxi`, ruleForm)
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