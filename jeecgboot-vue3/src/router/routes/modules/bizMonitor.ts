import type { AppRouteModule } from '/@/router/types';
import { LAYOUT } from '/@/router/constant';
import { t } from '/@/hooks/web/useI18n';

const bizMonitor: AppRouteModule = {
  path: '/monitor',
  name: 'Monitor',
  component: LAYOUT,
  redirect: '/monitor/bizMonitor/dashboard',
  meta: {
    orderNo: 100,
    icon: 'ant-design:monitor-outlined',
    title: '业务监控中心',
  },
  children: [
    {
      path: 'bizMonitor',
      name: 'BizMonitor',
      component: () => import('/@/views/monitor/bizMonitor/Dashboard.vue'),
      meta: {
        title: '实时业务看板',
      },
    },
    {
      path: 'alertRule',
      name: 'AlertRule',
      component: () => import('/@/views/monitor/bizMonitor/AlertRule.vue'),
      meta: {
        title: '预警规则配置',
      },
    },
  ],
};

export default bizMonitor;
