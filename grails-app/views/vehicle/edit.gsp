<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>Create new vehicle</title>
    <script type="text/javascript">
      const makes = ${raw(makes) as grails.converters.JSON};
      const models = ${raw(models) as grails.converters.JSON};

      $(document).ready(function () {
        $('#make').on("change", (function (value) {
          $('#model').empty();
          $('#model').append($('<option>', {value: '', text: 'Select model'}));
          $('#model').append(models.filter(m => m.make.id == value.target.value).map(m => $('<option>', {value: m.id, text: m.name})));
        }));
      });

    </script>
</head>

<body>

<g:form controller="vehicle" action="save" method="post">
    <label for="make">Make:</label>
    <g:select id="make" name="make" from="${makes}" optionKey="id" optionValue="name" value="${vehicle.model?.make?.id}"/>
    <br>

    <label for="modelId">Model:</label>
    <g:select id="model" name="modelId" from="${models}" optionKey="id" optionValue="name" value="${vehicle.model?.id}"/>
    <br>

    <label for="color">Color:</label>
    <g:textField type="text" id="color" name="color" required="required" value="${vehicle.color}"/>
    <br>

    <label for="plate">Plate:</label>
    <g:textField type="text" id="plate" name="plate" required="required" value="${vehicle.plate}"/>
    <br>

    <p>
        <vue:createApp vueJsFile="pages/vehicle/HondaSpecial.js">
            $('#make').on('change', () => {
                app.setMake($('#make').find(":selected").text());
            })
        </vue:createApp>
    </p>

    <g:submitButton name="save" value="Save"/>
</g:form>

</body>
</html>