<template>
  <svg aria-hidden="true" class="svg-icon" :style="style">
    <use :xlink:href="symbolId" />
  </svg>
</template>

<script setup lang="ts">
import { computed } from 'vue';

const props = defineProps({
  name: {
    type: String,
    required: true,
  },
  size: {
    type: [Number, String],
    default: 16,
  },
  color: {
    type: String,
    default: '',
  },
});

const symbolId = computed(() => `#icon-${props.name}`);
const style = computed(() => ({
  width: `${props.size}px`,
  height: `${props.size}px`,
  color: props.color,
}));
</script>

<style scoped>
.svg-icon {
  margin-right: 9px;
  display: inline-block;
  vertical-align: middle;
  fill: currentColor;
  overflow: hidden;
  transition: all 0.3s cubic-bezier(0.25, 0.8, 0.25, 1);
  cursor: pointer;
}

.svg-icon:hover {
  color: #FF6700; /* 悬停颜色 */
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.15)); /* 阴影效果 */
  opacity: 0.9;
}
</style>