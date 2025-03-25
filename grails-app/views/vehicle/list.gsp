<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>${message(code: "create.new.vehicle")}</title>
    <script type="text/javascript">
        $(document).ready(function () {
          console.log("vehicle list");
          console.log("vehicle list" + $.i18n.prop('create.new.vehicle'));
          $(".link").html($.i18n.prop('create.new.vehicle'))
        });
    </script>
</head>
<body>

<g:link class="link" controller="vehicle" action="create"></g:link>

<table border="1">
    <thead>
    <tr>
        <th>Vehicle ID</th>
        <th>Make</th>
        <th>Model</th>
        <th>Year</th>
        <th>Plate</th>
        <th>Color</th>
    </tr>
    </thead>
    <tbody>
    <g:each in="${vehicles}" var="vehicle">
        <tr>
            <td><g:link controller="vehicle" action="edit" params="[id: vehicle.id]">${vehicle.id}</g:link></td>
            <td>${vehicle.model?.make?.name}</td>
            <td>${vehicle.model?.name}</td>
            <td>${vehicle.model?.year}</td>
            <td>${vehicle.plate}</td>
            <td>${vehicle.color}</td>
        </tr>
    </g:each>
    </tbody>
</table>

</body>
</html>