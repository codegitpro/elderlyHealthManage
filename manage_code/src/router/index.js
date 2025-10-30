	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import leixing from '@/views/leixing/list'
	import yundongtixing from '@/views/yundongtixing/list'
	import yundongxiangmu from '@/views/yundongxiangmu/list'
	import yiliaojigouxinxi from '@/views/yiliaojigouxinxi/list'
	import yuyuejilu from '@/views/yuyuejilu/list'
	import jiuzhentixing from '@/views/jiuzhentixing/list'
	import syslog from '@/views/syslog/list'
    import menu_manage from '@/views/menu_manage/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import discussjiankangzixun from '@/views/discussjiankangzixun/list'
	import yundongjilu from '@/views/yundongjilu/list'
	import xiangmuleixing from '@/views/xiangmuleixing/list'
	import discussyiliaojigouxinxi from '@/views/discussyiliaojigouxinxi/list'
	import yonghu from '@/views/yonghu/list'
	import discussyundongxiangmu from '@/views/discussyundongxiangmu/list'
	import config from '@/views/config/list'
	import yinshijihua from '@/views/yinshijihua/list'
	import jiankangzixun from '@/views/jiankangzixun/list'
	import yundongjihua from '@/views/yundongjihua/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '公告资讯',
			component: news
		}
		,{
			path: '/leixing',
			name: '类型',
			component: leixing
		}
		,{
			path: '/yundongtixing',
			name: '运动提醒',
			component: yundongtixing
		}
		,{
			path: '/yundongxiangmu',
			name: '运动项目',
			component: yundongxiangmu
		}
		,{
			path: '/yiliaojigouxinxi',
			name: '医疗机构信息',
			component: yiliaojigouxinxi
		}
		,{
			path: '/yuyuejilu',
			name: '预约记录',
			component: yuyuejilu
		}
		,{
			path: '/jiuzhentixing',
			name: '就诊提醒',
			component: jiuzhentixing
		}
		,{
			path: '/syslog',
			name: '操作日志',
			component: syslog
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/discussjiankangzixun',
			name: '健康资讯评论-评论',
			component: discussjiankangzixun
		}
		,{
			path: '/yundongjilu',
			name: '运动记录',
			component: yundongjilu
		}
		,{
			path: '/xiangmuleixing',
			name: '项目类型',
			component: xiangmuleixing
		}
		,{
			path: '/discussyiliaojigouxinxi',
			name: '医疗机构信息评论-评论',
			component: discussyiliaojigouxinxi
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/discussyundongxiangmu',
			name: '运动项目评论-评论',
			component: discussyundongxiangmu
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/yinshijihua',
			name: '饮食计划',
			component: yinshijihua
		}
		,{
			path: '/jiankangzixun',
			name: '健康资讯',
			component: jiankangzixun
		}
		,{
			path: '/yundongjihua',
			name: '运动计划',
			component: yundongjihua
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
