<!-- 每个页面的内容都会放在一个白框中，因此把这个白框作为公共组件提取出来 -->

<template>
    <!-- 生成如下div嵌套的快捷输入：div.container>div.card>div.card-body，回车 -->
    <div class="container content-field"> <!-- 生成一个自适应大小的容器container，用来括住card -->
        <div class="card"> <!-- 生成一个card -->
            <div class="card-body"> <!-- 填写card中的内容 -->
                <slot></slot> <!-- 当作为组件定义时，要写slot，这样当其他组件调用该组件时，填充的内容才会正确放在slot里面 -->
            </div>
        </div>
    </div>
</template>

<script>
</script>

<style scoped>
div.content-field { /* 用来定义上边距 */
    margin-top: 20px;
}
</style>