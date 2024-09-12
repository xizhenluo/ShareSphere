<template>
    <div style="border: 1px solid #ccc;">
        <Toolbar 
        style="border-bottom: 1px solid #ccc;"
        :editor="editorRef"
        :defaultConfig="toolbarConfig"
        :mode="mode"
        />
        <Editor
        style="height: 400px; overflow-y: auto;"
        v-model="valueHtml"
        :defaultConfig="editorConfig"
        :mode="mode"
        @onCreated="handleCreated"
        />
    </div>
</template>

<script>
import '@wangeditor/editor/dist/css/style.css'
import { onBeforeUnmount, ref, shallowRef, watch, onMounted } from 'vue';
import { Editor, Toolbar } from '@wangeditor/editor-for-vue';

export default {
    name: 'MyEditor',
    components: {
        Editor,
        Toolbar,
    },
    props: {
        content: {
            type: String,
        },
    },
    emits: ['update:content'],

    setup(props, { emit }) {
        const editorRef = shallowRef();
        const valueHtml = ref(props.content);

        onMounted(() => {
            valueHtml.value = '';
        });

        watch(
            () => valueHtml.value,
            (val) => {
                emit('update:content', val);
            },
            {
                deep:true,
            },
        )
        
        const toolbarConfig = {};
        const editorConfig = {
            placeholder: '在此编辑正文内容',
        };

        onBeforeUnmount(() => {
            const editor = editorRef.value;
            if (editor == null) return;
            editor.destroy();
        })

        const handleCreated = editor => {
            editorRef.value = editor;
        }



        return {
            editorRef,
            valueHtml,
            mode: 'default',
            toolbarConfig,
            editorConfig,
            handleCreated,
        }
    }
}

</script>

<style lang="scss" scoped>

</style>