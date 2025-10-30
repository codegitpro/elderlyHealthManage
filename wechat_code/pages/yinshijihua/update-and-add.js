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
biaoti:"",
shipumingcheng:"",
shipufenlei:"",
suoxushicai:"",
shiyongriqi:"请选择日期",
fabushijian:"请选择时间",
showfabushijian:false,
yonghuming:"",
yonghuxingming:"",
beizhu:"",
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
let  ro=this.data.ro
if(options?.cross){
var obj = wx.getStorageSync('crossObj');
let refobjempty={}
for (var o in obj){
if(o=='biaoti'){
    refobjempty["biaoti"]=obj[o]
ro.biaoti = true;
continue;
}else{
}

if(o=='shipumingcheng'){
    refobjempty["shipumingcheng"]=obj[o]
ro.shipumingcheng = true;
continue;
}else{
}

if(o=='shipufenlei'){
    refobjempty["shipufenlei"]=obj[o]
ro.shipufenlei = true;
continue;
}else{
}

if(o=='suoxushicai'){
    refobjempty["suoxushicai"]=obj[o]
ro.suoxushicai = true;
continue;
}else{
}

if(o=='shiyongriqi'){
    refobjempty["shiyongriqi"]=obj[o]
ro.shiyongriqi = true;
continue;
}else{
}

if(o=='fabushijian'){
    refobjempty["fabushijian"]=obj[o]
ro.fabushijian = true;
continue;
}else{
}

if(o=='yonghuming'){
    refobjempty["yonghuming"]=obj[o]
ro.yonghuming = true;
continue;
}else{
}

if(o=='yonghuxingming'){
    refobjempty["yonghuxingming"]=obj[o]
ro.yonghuxingming = true;
continue;
}else{
}

if(o=='beizhu'){
    refobjempty["beizhu"]=obj[o]
ro.beizhu = true;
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
for (var o in data){
if(o=='biaoti') {
 if(!this.data.biaoti){
  dataEmpty["biaoti"] = data[o]
 }
}
if(o=='shipumingcheng') {
 if(!this.data.shipumingcheng){
  dataEmpty["shipumingcheng"] = data[o]
 }
}
if(o=='shipufenlei') {
 if(!this.data.shipufenlei){
  dataEmpty["shipufenlei"] = data[o]
 }
}
if(o=='suoxushicai') {
 if(!this.data.suoxushicai){
  dataEmpty["suoxushicai"] = data[o]
 }
}
if(o=='shiyongriqi') {
 if(!this.data.shiyongriqi){
  dataEmpty["shiyongriqi"] = data[o]
 }
}
if(o=='fabushijian') {
 if(!this.data.fabushijian){
  dataEmpty["fabushijian"] = data[o]
 }
}
if(o=='yonghuming') {
 if(!this.data.yonghuming){
  dataEmpty["yonghuming"] = data[o]
 }
}
if(o=='yonghuxingming') {
 if(!this.data.yonghuxingming){
  dataEmpty["yonghuxingming"] = data[o]
 }
}
if(o=='beizhu') {
 if(!this.data.beizhu){
  dataEmpty["beizhu"] = data[o]
 }
}
}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
 fabushijian:utils.getCurrentDate("yMDhms"),
}
this.setData(objtemp);

this.setData(dataEmpty)
}else {
this.setData({
})
}
// ss读取
let sessionReadArr=[]
 if(!this.data.yonghuming&&getApp().globalData.userInfo.yonghuming){
 let yonghuming= getApp().globalData.userInfo.yonghuming
 ro.yonghuming=true
 this.setData({
   yonghuming,
  })
 sessionReadArr.push('yonghuming')
 }
 if(!this.data.yonghuxingming&&getApp().globalData.userInfo.yonghuxingming){
 let yonghuxingming= getApp().globalData.userInfo.yonghuxingming
 ro.yonghuxingming=true
 this.setData({
   yonghuxingming,
  })
 sessionReadArr.push('yonghuxingming')
 }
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
fabushijian:utils.getCurrentDate("yMDhms")
})




},
getUUID () {
return new Date().getTime();
},
onUnload: function () {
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




























shiyongriqiChange(e) {
this.setData({
shiyongriqi: e.detail.value
})
let h = this.data;
let c=this.data
let d2 = this.data
},







 onfabushijianTap(){
this.setData({
showfabushijian: true,
})
let c = this.data;
},
fabushijianTap(e) {
this.setData({
fabushijian: e.detail.data
})

let c = this.data;
},














async submit() {
let that = this
var query = wx.createSelectorQuery();

if(this.data.shiyongriqi?.includes("请选择") || this.data.shiyongriqi==""){
wx.showToast({
icon: "none",
title: `食用日期不能为空`,
})
return
}
if(this.data.fabushijian?.includes("请选择") || this.data.fabushijian==""){
wx.showToast({
icon: "none",
title: `发布时间不能为空`,
})
return
}

const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
biaoti: this.data.biaoti,
shipumingcheng: this.data.shipumingcheng,
shipufenlei: this.data.shipufenlei,
suoxushicai: this.data.suoxushicai,
shiyongriqi: this.data.shiyongriqi,
fabushijian: this.data.fabushijian,
yonghuming: this.data.yonghuming,
yonghuxingming: this.data.yonghuxingming,
beizhu: this.data.beizhu,
}
const detailId= getApp().globalData.detailId
const tableName= `yinshijihua`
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
let corssRes = await list(`yinshijihua`, params)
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
await update(`yinshijihua`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`yinshijihua`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`yinshijihua`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`yinshijihua`, ruleForm)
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