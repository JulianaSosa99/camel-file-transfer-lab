import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class FileTransferRoute extends RouteBuilder {

    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new FileTransferRoute());
        main.run();
    }

    @Override
    public void configure() throws Exception {

        from("file:C:/Cursos/IntegracionSistemas/camel-lab/taller-camel-lab/input?noop=true")
                .filter(header("CamelFileName").endsWith(".csv"))
                .filter(header("CamelFileName").contains("ventas"))
                .log("Procesando archivo: ${file:name} - ${date:now}")
                .process(exchange -> {
                    String body = exchange.getIn().getBody(String.class);
                    exchange.getMessage().setBody(body.toUpperCase());
                })
                .to("file:C:/Cursos/IntegracionSistemas/camel-lab/taller-camel-lab/output")
                .to("file:C:/Cursos/IntegracionSistemas/camel-lab/taller-camel-lab/archived");

    }
}