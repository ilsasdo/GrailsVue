<%@ page import="org.springframework.web.servlet.support.RequestContextUtils" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${title}</title>
    <meta name="layout" content="main"/>
    <script src="https://unpkg.com/vue@3.3.4/dist/vue.global.prod.js"></script>
</head>

<body>

<script type="module">
  import i18nPlugin from "/GrailsVue/static/js/i18n.js"
  import App from "/GrailsVue/static/js/vue/${vueJsFile}"

  const {createApp} = Vue;

  // required to let JQuery load the translations
  $(document).ready(function () {
    createApp({
      components: {
        App
      }
    }).use(i18nPlugin, {language: '${RequestContextUtils.getLocale(request)?.language ?: "it"}'})
    .mount('#ssk-vue-app')
  })
</script>

<div id="ssk-vue-app">
    <app></app>
</div>
</body>
</html>
