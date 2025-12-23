<template>
  <div v-if="isLoading" class="loading-container">
    <div ref="lottieContainer"></div>
  </div>
</template>

<script>
import lottie from 'lottie-web';
import loadingAnimation from '@/assets/loading2.json';

export default {
  data() {
    return {
      isLoading: false
    };
  },
  mounted() {
    this.lottieInstance = lottie.loadAnimation({
      container: this.$refs.lottieContainer,
      renderer: 'svg',
      loop: true,
      autoplay: false,
      animationData: loadingAnimation
    });
  },
  methods: {
    startLoading() {
      this.isLoading = true;
      this.lottieInstance.play();
    },
    stopLoading() {
      this.isLoading = false;
      this.lottieInstance.stop();
    }
  }
};
</script>

<style>
.loading-container {
  /* 自定义样式 */
}
</style>
