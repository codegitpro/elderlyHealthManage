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
yundongxingshi:"",
xiaohaonengliang:"",
kaishishijian:"请选择时间",
showkaishishijian:false,
jieshushijian:"请选择时间",
showjieshushijian:false,
jilushijian:"请选择时间",
showjilushijian:false,
yonghuming:"",
yonghuxingming:"",
tixingshijian:"请选择时间",
showtixingshijian:false,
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
if(o=='xiangmumingcheng'){
    refobjempty["xiangmumingcheng"]=obj[o]
ro.xiangmumingcheng = true;
continue;
}else{
}

if(o=='yundongxingshi'){
    refobjempty["yundongxingshi"]=obj[o]
ro.yundongxingshi = true;
continue;
}else{
}

if(o=='xiaohaonengliang'){
    refobjempty["xiaohaonengliang"]=obj[o]
ro.xiaohaonengliang = true;
continue;
}else{
}

if(o=='kaishishijian'){
    refobjempty["kaishishijian"]=obj[o]
ro.kaishishijian = true;
continue;
}else{
}

if(o=='jieshushijian'){
    refobjempty["jieshushijian"]=obj[o]
ro.jieshushijian = true;
continue;
}else{
}

if(o=='jilushijian'){
    refobjempty["jilushijian"]=obj[o]
ro.jilushijian = true;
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

if(o=='tixingshijian'){
    refobjempty["tixingshijian"]=obj[o]
ro.tixingshijian = true;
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
if(o=='xiangmumingcheng') {
 if(!this.data.xiangmumingcheng){
  dataEmpty["xiangmumingcheng"] = data[o]
 }
}
if(o=='yundongxingshi') {
 if(!this.data.yundongxingshi){
  dataEmpty["yundongxingshi"] = data[o]
 }
}
if(o=='xiaohaonengliang') {
 if(!this.data.xiaohaonengliang){
  dataEmpty["xiaohaonengliang"] = data[o]
 }
}
if(o=='kaishishijian') {
 if(!this.data.kaishishijian){
  dataEmpty["kaishishijian"] = data[o]
 }
}
if(o=='jieshushijian') {
 if(!this.data.jieshushijian){
  dataEmpty["jieshushijian"] = data[o]
 }
}
if(o=='jilushijian') {
 if(!this.data.jilushijian){
  dataEmpty["jilushijian"] = data[o]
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
if(o=='tixingshijian') {
 if(!this.data.tixingshijian){
  dataEmpty["tixingshijian"] = data[o]
 }
}
}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
 kaishishijian:utils.getCurrentDate("yMDhms"),
 jieshushijian:utils.getCurrentDate("yMDhms"),
 jilushijian:utils.getCurrentDate("yMDhms"),
 tixingshijian:utils.getCurrentDate("yMDhms"),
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
jilushijian:utils.getCurrentDate("yMDhms")
})




this.setData({
tixingshijian:utils.getCurrentDate("yMDhms")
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


























 onkaishishijianTap(){
this.setData({
showkaishishijian: true,
})
let c = this.data;
},
kaishishijianTap(e) {
this.setData({
kaishishijian: e.detail.data
})

let c = this.data;
},







 onjieshushijianTap(){
this.setData({
showjieshushijian: true,
})
let c = this.data;
},
jieshushijianTap(e) {
this.setData({
jieshushijian: e.detail.data
})

let c = this.data;
},







 onjilushijianTap(){
this.setData({
showjilushijian: true,
})
let c = this.data;
},
jilushijianTap(e) {
this.setData({
jilushijian: e.detail.data
})

let c = this.data;
},















 ontixingshijianTap(){
this.setData({
showtixingshijian: true,
})
let c = this.data;
},
tixingshijianTap(e) {
this.setData({
tixingshijian: e.detail.data
})

let c = this.data;
},


async submit() {
let that = this
var query = wx.createSelectorQuery();

if(this.data.kaishishijian?.includes("请选择") || this.data.kaishishijian==""){
wx.showToast({
icon: "none",
title: `开始时间不能为空`,
})
return
}
if(this.data.jieshushijian?.includes("请选择") || this.data.jieshushijian==""){
wx.showToast({
icon: "none",
title: `结束时间不能为空`,
})
return
}
if(this.data.jilushijian?.includes("请选择") || this.data.jilushijian==""){
wx.showToast({
icon: "none",
title: `记录时间不能为空`,
})
return
}
if(this.data.tixingshijian?.includes("请选择") || this.data.tixingshijian==""){
wx.showToast({
icon: "none",
title: `提醒时间不能为空`,
})
return
}

const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
xiangmumingcheng: this.data.xiangmumingcheng,
yundongxingshi: this.data.yundongxingshi,
xiaohaonengliang: this.data.xiaohaonengliang,
kaishishijian: this.data.kaishishijian,
jieshushijian: this.data.jieshushijian,
jilushijian: this.data.jilushijian,
yonghuming: this.data.yonghuming,
yonghuxingming: this.data.yonghuxingming,
tixingshijian: this.data.tixingshijian,
}
const detailId= getApp().globalData.detailId
const tableName= `yundongtixing`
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
let corssRes = await list(`yundongtixing`, params)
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
await update(`yundongtixing`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`yundongtixing`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`yundongtixing`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`yundongtixing`, ruleForm)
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