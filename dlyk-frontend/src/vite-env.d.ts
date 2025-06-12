/// <reference types="vite/client" />
/// <reference types="vite/client" />
/// <reference types="vite-plugin-svg-icons/client" />
/**
 * 定义全局变量
 */
interface ImportMetaEnv {
  readonly VITE_API_BASE: string
  readonly VITE_TOKEN_KEY?: string
  readonly VITE_API_PREFIX?: string
  // 其他环境变量...
}

interface ImportMeta {
  readonly env: ImportMetaEnv
}

declare module 'virtual:svg-icons-register' {
  const component: any;
  export default component;
}
declare module "nprogress";