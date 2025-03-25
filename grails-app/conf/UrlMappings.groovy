class UrlMappings {

	static mappings = {

        "/js/i18n/${messageProperty}" {
            controller = "locale"
            action = "messageProperties"
        }

        "/$controller/$action?/$id?(.$format)?"{
            constraints {
                // apply constraints here
            }
        }

        "/"(view:"/index")
        "500"(view:'/error')
	}
}
