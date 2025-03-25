<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>Vehicle List</title>
</head>

<body>

<g:link controller="vehicle" action="create">Create new Vehicle</g:link>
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