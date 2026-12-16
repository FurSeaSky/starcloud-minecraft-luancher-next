import { h, render, ref } from 'vue';
import LsMessageHost from './LsMessageHost.vue';
export const lsMessages = ref([]);
let seed = 0;
let hostMounted = false;
const DEFAULT_DURATION = 3000;
function remove(id) {
    const i = lsMessages.value.findIndex(m => m.id === id);
    if (i >= 0)
        lsMessages.value.splice(i, 1);
}
function push(type, opts) {
    mountHost();
    const item = {
        id: ++seed,
        type,
        ...(typeof opts === 'string' ? { content: opts } : opts),
    };
    lsMessages.value.push(item);
    const duration = item.duration ?? DEFAULT_DURATION;
    if (duration > 0)
        window.setTimeout(() => remove(item.id), duration);
    return item.id;
}
/** 把宿主渲染到 body 下的一次性容器（幂等） */
function mountHost() {
    if (hostMounted)
        return;
    hostMounted = true;
    const box = document.createElement('div');
    box.id = 'ls-message-host';
    document.body.appendChild(box);
    render(h(LsMessageHost), box);
}
export const LsMessage = {
    success: (opts) => push('success', opts),
    warning: (opts) => push('warning', opts),
    error: (opts) => push('error', opts),
    info: (opts) => push('info', opts),
    /** 手动移除一条消息 */
    remove,
};
export default LsMessage;
