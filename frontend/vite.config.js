import { defineConfig } from 'vite'
import { resolve } from 'path'
import vue from '@vitejs/plugin-vue'

// https://vitejs.dev/config/
export default defineConfig({
  publicDir: '../web-app',

  build: {
    minify: true,
    assetsInlineLimit: 0,
    lib: {
      entry: resolve(__dirname, 'src/main.js'),
      name: 'DashboardFrontend',
      // the proper extensions will be added automatically
      fileName: 'dashboard-frontend',
    },
  },

  test: {
    globals: true,
    environment: "jsdom",
    setupFiles: ["test/setup.js"]
  },

  plugins: [vue()],

  // allows smaller builds and avoid the "process symbol not found" error
  define: {
    'process.env.NODE_ENV': '"production"',
    // enable hydration mismatch details in production build
    '__VUE_PROD_HYDRATION_MISMATCH_DETAILS__': 'true',
    '__VUE_PROD_DEVTOOLS__': 'false',
    '__VUE_OPTIONS_API__': 'true'
  }
})
