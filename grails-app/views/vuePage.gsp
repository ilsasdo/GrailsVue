<%@ page import="org.springframework.web.servlet.support.RequestContextUtils" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${title}</title>
    <meta name="layout" content="main"/>
</head>

<body>

<vue:createApp vueJsFile="${vueJsFile}"/>

</body>
</html>
