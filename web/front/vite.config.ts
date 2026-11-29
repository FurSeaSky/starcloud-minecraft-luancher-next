import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  // Krema loads production assets from disk, so the bundle must not assume a server root.
  base: './',
  server: {
    port: 5173,
    strictPort: true,
  },
})
