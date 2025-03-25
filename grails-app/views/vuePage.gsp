<%@ page import="org.springframework.web.servlet.support.RequestContextUtils" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${title}</title>
    <meta name="layout" content="main"/>
    <script src="https://unpkg.com/vue@3.3.4/dist/vue.global.prod.js"></script>
</head>

<body>

<script type="module">
  import App from "/static/js/vue/${vueJsFile}"

  const {createApp} = Vue;

  createApp({
    components: {
      App
    }
  }).mount('#vue-app')
</script>

<div id="vue-app">
    <app></app>
</div>
</body>
</html>
