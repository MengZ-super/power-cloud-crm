/// <reference types="vite/client" />
/// <reference types="vite/client" />

interface ImportMetaEnv {
  readonly VITE_API_BASE: string
  readonly VITE_TOKEN_KEY?: string
  readonly VITE_API_PREFIX?: string
  // 其他环境变量...
}

interface ImportMeta {
  readonly env: ImportMetaEnv
}