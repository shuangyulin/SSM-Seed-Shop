export default {
	baseUrl: 'http://localhost:8080/ssmci5gjw6e/',
	name: '/ssmci5gjw6e',
	indexNav: [
		{
			name: '种子信息',
			url: '/index/zhongzixinxi',
		},
		{
			name: '店铺信息',
			url: '/index/dianpuxinxi',
		},
		{
			name: '社区交流',
			url: '/index/forum'
		}, 
		{
			name: '农产资讯',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '社区交流',
			refTable: 'forumtype',
			refColumn: 'typename',
		},
		{
			name: '农产资讯',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
