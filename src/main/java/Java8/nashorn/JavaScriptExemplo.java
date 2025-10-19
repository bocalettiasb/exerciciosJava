package Java8.nashorn;

import javax.script.Bindings;
import javax.script.ScriptContext;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import java.io.FileReader;

public class JavaScriptExemplo {

    public static void main(String[] args) {

        //TODO Verificar o porquê não funciona
        ScriptEngine scriptEngine = new ScriptEngineManager().getEngineByName("Nashorn");

        Bindings bindings = scriptEngine.getBindings(ScriptContext.ENGINE_SCOPE);

        bindings.put("goodbye", "Até logo!!!");

        try {
            scriptEngine.eval(new FileReader("olaMundo.js"));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
