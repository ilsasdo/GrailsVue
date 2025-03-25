<%@ page import="org.springframework.web.servlet.support.RequestContextUtils" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${title}</title>
    <meta name="layout" content="main"/>
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script src="https://unpkg.com/vue@3.3.4/dist/vue.global.prod.js"></script>
</head>

<body>

<vue:createApp vueJsFile="${vueJsFile}"/>

</body>
</html>
