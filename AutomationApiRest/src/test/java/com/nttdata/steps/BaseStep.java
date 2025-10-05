package com.nttdata.steps;
import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.util.SystemEnvironmentVariables;

public class BaseStep {
    protected String getSerenityProperty(String key){
        //carga variables de serenty.properties
        EnvironmentVariables vars = SystemEnvironmentVariables.createEnvironmentVariables();
        //obtiene la propiedad del environment actual
        return EnvironmentSpecificConfiguration.from(vars).getProperty(key);
    }
}
