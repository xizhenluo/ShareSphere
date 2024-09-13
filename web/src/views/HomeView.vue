<template>
  <ContentField>
    <div id="carouselExampleAutoplaying" class="carousel slide" data-bs-ride="carousel">
      <div class="carousel-indicators">
        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="0" class="active"
          aria-current="true" aria-label="Slide 1"></button>
        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="1" aria-label="Slide 2"></button>
        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="2" aria-label="Slide 3"></button>
      </div>
      <div class="carousel-inner">
        <div class="carousel-item active" data-bs-interval="3000">
          <img
            src="https://ts1.cn.mm.bing.net/th/id/R-C.54bcf451dac7e1e884dfcdb52653e3e4?rik=LswzczgAFRPgGA&riu=http%3a%2f%2fwww.netbian.com%2fd%2ffile%2f20130413%2fa18086326fb522ddcb2b4a0d91ca11af.jpg&ehk=7RAUhy%2fGElftlxM31p99V6uWObH%2fDYUZvdLWn5%2bdMq8%3d&risl=&pid=ImgRaw&r=0"
            class="d-block w-100" alt="...">
          <div class="carousel-caption d-none d-md-block">
            <h5>First slide label</h5>
            <p>Some representative placeholder content for the first slide.</p>
          </div>
        </div>
        <div class="carousel-item" data-bs-interval="3000">
          <img
            src="https://ts1.cn.mm.bing.net/th/id/R-C.dc37553c657207e59fc4b82295596b63?rik=WaqfBDeyqc6WXQ&riu=http%3a%2f%2fwww.deskcar.com%2fdesktop%2ffengjing%2f20122400041%2f13.jpg&ehk=SiBEDc5FZq%2bwJ4wtfJc%2bN6ZVfatwZrSO3CxZWnsKnmI%3d&risl=&pid=ImgRaw&r=0"
            class="d-block w-100" alt="...">
          <div class="carousel-caption d-none d-md-block">
            <h5>FSecond slide label</h5>
            <p>Some representative placeholder content for the second slide.</p>
          </div>
        </div>
        <div class="carousel-item" data-bs-interval="3000">
          <img
            src="https://img.zcool.cn/community/01936a58be7362a801219c77fe8358.jpg?x-oss-process=image/auto-orient,1/resize,m_lfit,w_1280,limit_1/sharpen,100"
            class="d-block w-100" alt="...">
          <div class="carousel-caption d-none d-md-block">
            <h5>Third slide label</h5>
            <p>Some representative placeholder content for the third slide.</p>
          </div>
        </div>
      </div>
      <button class="carousel-control-prev" type="button" data-bs-target="#carouselExampleAutoplaying"
        data-bs-slide="prev">
        <span class="carousel-control-prev-icon" aria-hidden="true"></span>
        <span class="visually-hidden">Previous</span>
      </button>
      <button class="carousel-control-next" type="button" data-bs-target="#carouselExampleAutoplaying"
        data-bs-slide="next">
        <span class="carousel-control-next-icon" aria-hidden="true"></span>
        <span class="visually-hidden">Next</span>
      </button>
    </div>
  </ContentField>
</template>

<script>
import ContentField from '../components/ContentField.vue'

export default {
  components: {
    ContentField,
  }
}
</script>
