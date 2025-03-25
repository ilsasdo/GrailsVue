<%@ page import="org.springframework.web.servlet.support.RequestContextUtils" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${title}</title>
    <meta name="layout" content="main"/>
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script src="https://unpkg.com/vue@3.3.4/dist/vue.global.prod.js"></script>
</head>

<body>

<script type="module">
  import i18nPlugin from "/static/js/vue/plugins/i18n.js"
  import App from "/static/js/vue/${vueJsFile}"

  const {createApp} = Vue;

  // required to let JQuery load the translations
  $(document).ready(function () {
    createApp({
      components: {
        App
      }
    }).use(i18nPlugin, {language: '${RequestContextUtils.getLocale(request)?.language ?: "it"}'})
    .mount('#vue-app')
  })
</script>

<div id="vue-app">
    <app></app>
</div>
</body>
</html>
