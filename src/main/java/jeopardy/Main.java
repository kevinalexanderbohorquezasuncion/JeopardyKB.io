package jeopardy;

/*

AUTOR: KEVIN ALEXANDER BOHORQUEZ ASUNCION

*/
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Main {

     static final String[] C= {
        "GESTION DE DATOS POO","ARCHIVOS","PROTOCOLO HTTP","PROTOCOLOS TCP Y UDP","PROGRAMACION SERVIDORES"
    };

     record Q(int c,int l,String text,String[] opts,int correct) {

    }

     static final Q[] BANK= {
        new Q(0,0,"¿Que es la gestion de datos en POO?",new String[] {
            "1) Administrar y organizar datos","2) Crear imagenes","3) Diseñar paginas","4) Instalar programas"
        },1),
        new Q(0,1,"¿Que clase permite almacenar listas dinamicas?",new String[] {
            "1) Scanner","2) ArrayList","3) JFrame","4) System"
        },2),
        new Q(0,2,"¿Que es el encapsulamiento?",new String[] {
            "1) Eliminar objetos","2) Ocultar y proteger datos","3) Crear archivos","4) Conectar redes"
        },2),
        new Q(0,3,"¿Que metodo permite obtener el valor de un atributo?",new String[] {
            "1) Setter","2) Constructor","3) Getter","4) Main"
        },3),
        new Q(0,4,"¿Que palabra permite heredar de una clase?",new String[] {
            "1) implements","2) extends","3) import","4) static"
        },2),
        new Q(0,5,"¿Que estructura almacena datos clave-valor?",new String[] {
            "1) HashMap","2) Scanner","3) FileReader","4) Thread"
        },1),
        new Q(0,6,"¿Que es un objeto?",new String[] {
            "1) Un archivo","2) Una instancia de una clase","3) Un protocolo","4) Un paquete"
        },2),
        new Q(0,7,"¿Que modificador permite acceder desde cualquier clase?",new String[] {
            "1) private","2) protected","3) public","4) final"
        },3),
        new Q(0,8,"¿Que es el polimorfismo?",new String[] {
            "1) Una clase sin metodos","2) Diferentes comportamientos mediante una misma interfaz","3) Eliminar variables","4) Guardar archivos"
        },2),
        new Q(0,9,"¿Que interfaz permite recorrer colecciones?",new String[] {
            "1) Iterator","2) JFrame","3) File","4) Scanner"
        },1),
        new Q(1,0,"¿Que clase permite leer archivos por caracteres?",new String[] {
            "1) FileReader","2) FileOutputStream","3) Socket","4) ServerSocket"
        },1),
        new Q(1,1,"¿Que clase permite escribir caracteres?",new String[] {
            "1) FileInputStream","2) FileWriter","3) DatagramSocket","4) Scanner"
        },2),
        new Q(1,2,"¿Que clases trabajan con archivos en modo byte?",new String[] {
            "1) FileReader y FileWriter","2) FileInputStream y FileOutputStream","3) BufferedReader y PrintWriter","4) String y Scanner"
        },2),
        new Q(1,3,"¿Que clase permite acceso aleatorio a un archivo?",new String[] {
            "1) FileReader","2) Scanner","3) RandomAccessFile","4) BufferedWriter"
        },3),
        new Q(1,4,"¿Que metodo permite leer datos de un archivo?",new String[] {
            "1) read()","2) write()","3) close()","4) delete()"
        },1),
        new Q(1,5,"¿Que metodo permite escribir datos?",new String[] {
            "1) read()","2) write()","3) next()","4) scan()"
        },2),
        new Q(1,6,"¿Que metodo permite cerrar un archivo?",new String[] {
            "1) stop()","2) finish()","3) close()","4) end()"
        },3),
        new Q(1,7,"¿Que modo permite leer y escribir con RandomAccessFile?",new String[] {
            "1) r","2) w","3) rw","4) x"
        },3),
        new Q(1,8,"¿Que metodo cambia la posicion del puntero?",new String[] {
            "1) seek()","2) move()","3) next()","4) locate()"
        },1),
        new Q(1,9,"¿Que estructura permite cerrar archivos automaticamente?",new String[] {
            "1) if","2) switch","3) try-with-resources","4) while"
        },3),
        new Q(2,0,"¿Que significa HTTP?",new String[] {
            "1) HyperText Transfer Protocol","2) High Transfer Text Program","3) Host Transfer Protocol","4) Hyper Tool Transfer"
        },1),
        new Q(2,1,"¿Que metodo HTTP solicita informacion?",new String[] {
            "1) POST","2) GET","3) DELETE","4) PATCH"
        },2),
        new Q(2,2,"¿Que metodo HTTP envia datos al servidor?",new String[] {
            "1) GET","2) HEAD","3) POST","4) TRACE"
        },3),
        new Q(2,3,"¿Que significa el codigo HTTP 404?",new String[] {
            "1) Correcto","2) No encontrado","3) Error del servidor","4) Redireccion"
        },2),
        new Q(2,4,"¿Que significa el codigo HTTP 200?",new String[] {
            "1) Solicitud exitosa","2) Error","3) No autorizado","4) No encontrado"
        },1),
        new Q(2,5,"¿Cual es la version segura de HTTP?",new String[] {
            "1) FTP","2) UDP","3) HTTPS","4) SMTP"
        },3),
        new Q(2,6,"¿Que parte de una solicitud HTTP contiene los datos enviados?",new String[] {
            "1) Body","2) Monitor","3) Teclado","4) Memoria RAM"
        },1),
        new Q(2,7,"¿Que metodo HTTP elimina un recurso?",new String[] {
            "1) GET","2) DELETE","3) POST","4) OPTIONS"
        },2),
        new Q(2,8,"¿Quien recibe las solicitudes HTTP?",new String[] {
            "1) Servidor web","2) Impresora","3) Scanner","4) Compilador"
        },1),
        new Q(2,9,"¿Que significa el codigo HTTP 500?",new String[] {
            "1) Solicitud correcta","2) No encontrado","3) Error interno del servidor","4) Redireccion"
        },3),
        new Q(3,0,"¿Que significa TCP?",new String[] {
            "1) Transfer Control Program","2) Transmission Control Protocol","3) Text Communication Protocol","4) Transfer Computer Process"
        },2),
        new Q(3,1,"¿Que significa UDP?",new String[] {
            "1) User Datagram Protocol","2) Universal Data Program","3) User Digital Process","4) Unit Data Protocol"
        },1),
        new Q(3,2,"¿Que protocolo garantiza la entrega ordenada de datos?",new String[] {
            "1) UDP","2) TCP","3) HTTP","4) FTP"
        },2),
        new Q(3,3,"¿Que protocolo no establece conexion previa?",new String[] {
            "1) TCP","2) HTTPS","3) UDP","4) HTTP"
        },3),
        new Q(3,4,"¿Que protocolo utiliza establecimiento de conexion?",new String[] {
            "1) UDP","2) TCP","3) DNS","4) DHCP"
        },2),
        new Q(3,5,"¿Cual es una caracteristica de UDP?",new String[] {
            "1) Garantiza siempre la entrega","2) Tiene menor sobrecarga","3) Requiere conexion previa","4) Ordena todos los paquetes"
        },2),
        new Q(3,6,"¿Que protocolo se usa frecuentemente en comunicaciones en tiempo real?",new String[] {
            "1) UDP","2) FTP","3) SMTP","4) POP3"
        },1),
        new Q(3,7,"¿Que mecanismo utiliza TCP para recuperar datos perdidos?",new String[] {
            "1) Reintentos y confirmaciones","2) Eliminar paquetes","3) Apagar el servidor","4) Cambiar la IP"
        },1),
        new Q(3,8,"¿En que capa del modelo TCP/IP trabajan TCP y UDP?",new String[] {
            "1) Aplicacion","2) Transporte","3) Fisica","4) Presentacion"
        },2),
        new Q(3,9,"¿Que identifica un puerto TCP o UDP?",new String[] {
            "1) Una aplicacion o servicio","2) Una pantalla","3) Un archivo","4) Un lenguaje"
        },1),
        new Q(4,0,"¿Que es un servidor?",new String[] {
            "1) Un equipo o programa que ofrece servicios","2) Un editor de texto","3) Una variable","4) Un archivo"
        },1),
        new Q(4,1,"¿Que clase permite crear un servidor TCP en Java?",new String[] {
            "1) Socket","2) ServerSocket","3) Scanner","4) FileReader"
        },2),
        new Q(4,2,"¿Que clase conecta un cliente con un servidor TCP?",new String[] {
            "1) File","2) ServerSocket","3) Socket","4) BufferedWriter"
        },3),
        new Q(4,3,"¿Que metodo acepta conexiones en ServerSocket?",new String[] {
            "1) read()","2) accept()","3) connect()","4) send()"
        },2),
        new Q(4,4,"¿Que es el modelo cliente-servidor?",new String[] {
            "1) Modelo de comunicacion entre clientes y servidores","2) Un tipo de archivo","3) Un bucle","4) Una clase abstracta"
        },1),
        new Q(4,5,"¿Que objeto permite recibir datos de un socket?",new String[] {
            "1) InputStream","2) FileWriter","3) PrintWriter","4) JFrame"
        },1),
        new Q(4,6,"¿Que objeto permite enviar texto por un socket?",new String[] {
            "1) FileReader","2) PrintWriter","3) RandomAccessFile","4) JFrame"
        },2),
        new Q(4,7,"¿Que es un puerto de servidor?",new String[] {
            "1) Identificador de un servicio de red","2) Una carpeta","3) Una clase","4) Un metodo"
        },1),
        new Q(4,8,"¿Que metodo permite cerrar un socket?",new String[] {
            "1) stop()","2) finish()","3) close()","4) end()"
        },3),
        new Q(4,9,"¿Que permite la programacion multihilo en un servidor?",new String[] {
            "1) Atender varias tareas concurrentemente","2) Eliminar clientes","3) Evitar conexiones","4) Crear solamente archivos"
        },1)
    };
    static final Map<String,Room> ROOMS=new ConcurrentHashMap<>();

     static class Room {
        String code;
        boolean solo;
        String[] names=new String[2],tokens=new String[2];
        int[] scores= {
            0,0
        };
        boolean[][] used=new boolean[5][10];
        int turn=0,cat=-1,level=-1,challenger=-1;
        String phase="WAITING",message="Esperando al segundo jugador.";
        Room(String c,String n,boolean solo) {
            code=c;
            this.solo=solo;
            names[0]=n;
            tokens[0]=UUID.randomUUID().toString();
            if(solo) {
                phase="PLAYING";
                message="Partida individual iniciada. ¡Responde las 50 preguntas!";
            }
        }
        int player(String t) {
            for(int i=0;
            i<2;
            i++)if(tokens[i]!=null&&tokens[i].equals(t))return i;
            return -1;

        }
        Q q() {
            for(Q x:BANK)if(x.c==cat&&x.l==level)return x;
            return null;

        }
        Map<String,Object> state(int p) {
            Map<String,Object> m=new LinkedHashMap<>();
            m.put("room",code);
            m.put("names",names);
            m.put("scores",scores);
            m.put("used",used);
            m.put("turn",turn);
            m.put("phase",phase);
            m.put("message",message);
            m.put("me",p);
            m.put("ready",solo || names[1]!=null);
            m.put("solo",solo);
            m.put("cat",cat);
            m.put("level",level);
            m.put("value",level<0?0:(level+1)*100);
            m.put("challenger",challenger);
            if(q()!=null) {
                m.put("question",q().text);
                m.put("options",q().opts);

            }
            if(phase.equals("FINISHED"))m.put("winner",solo?names[0]:(scores[0]>scores[1]?names[0]:scores[1]>scores[0]?names[1]:"EMPATE"));
            return m;

        }

         void ok(boolean b,String msg) {
            if(!b)throw new IllegalArgumentException(msg);

        }
        void start(int p) {
            ok(p==0&&phase.equals("WAITING")&&(solo||names[1]!=null),"El anfitrión inicia cuando estén los dos jugadores.");
            phase="PLAYING";
            message="¡Partida iniciada!";

        }
        void select(int p,int c,int l) {
                     ok(phase.equals("PLAYING")&&p==turn,"No es tu turno o no se puede seleccionar ahora.");
            ok(c>=0&&c<5&&l>=0&&l<10&&!used[c][l],"Casilla no disponible.");
            cat=c;
            level=l;
            phase="QUESTION";
            message=names[p]+" está respondiendo.";

        }

         void answer(int p,int a) {
            boolean ch=phase.equals("CHALLENGE_ANSWER");
            int who=ch?challenger:turn;
            ok((phase.equals("QUESTION")||ch)&&p==who,"No te corresponde responder.");
            boolean right=a==q().correct;
            int pts=(level+1)*100;
            scores[p]+=right?pts:-pts;
            if(!ch&&!right) {
                challenger=1-turn;
                phase="CHALLENGE";
                message="Respuesta incorrecta. "+names[challenger]+" puede aceptar el desafío.";

            }
            else finish(names[p]+(right?" acertó.":" falló."));

        }

         void challenge(int p,boolean accept) {
            ok(!solo&&phase.equals("CHALLENGE")&&p==challenger,"No tienes un desafío pendiente.");
            if(accept) {
                phase="CHALLENGE_ANSWER";
                message=names[p]+" aceptó el desafío.";

            }
            else finish(names[p]+" rechazó el desafío.");

        }

         void finish(String msg) {
            used[cat][level]=true;
            cat=level=challenger=-1;
            if(!solo) turn=1-turn;
            boolean all=true;
            for(boolean[] r:used)for(boolean b:r)if(!b)all=false;
            phase=all?"FINISHED":"PLAYING";
            message=all?(solo?"¡Has completado las 50 preguntas!":"¡Juego terminado!"):(solo?msg+" Continúa con otra pregunta.":msg+" Turno de "+names[turn]+".");

        }

         void restart(int p) {
            ok(p==0&&phase.equals("FINISHED"),"Solo el anfitrión puede reiniciar al terminar.");
            scores=new int[] {
                0,0
            };
            used=new boolean[5][10];
            turn=0;
            cat=level=challenger=-1;
            phase=solo?"PLAYING":"PLAYING";
            message=solo?"Nueva partida individual iniciada.":"Nueva partida iniciada.";

        }

    }

     public static void main(String[] args) throws Exception  {
                int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
                HttpServer server = HttpServer.create( new InetSocketAddress("0.0.0.0", port), 0);
                server.createContext("/api/", Main::api);
                server.createContext("/JeopardyKB", Main::web);
                server.setExecutor(Executors.newCachedThreadPool());
                server.start();
                System.out.println("Jeopardy activo en puerto " + port);

        
                // Abrir el navegador automaticamente al ejecutar en el equipo local.
                // En Render no se intenta abrir un navegador en el servidor remoto.
                if (System.getenv("PORT") == null && !java.awt.GraphicsEnvironment.isHeadless())  {

                        try  {
                                java.awt.Desktop.getDesktop().browse(
                                        URI.create("http://localhost:" + port + "/JeopardyKB/")
                                );

                
            }
             catch (Exception e)  {

                                System.out.println("No se pudo abrir el navegador: " + e.getMessage());

                
            }

            
        }

        
    }

     static void api(HttpExchange x)throws IOException {
        cors(x);
        if(x.getRequestMethod().equals("OPTIONS")) {
            x.sendResponseHeaders(204,-1);
            return;

        }
        try {
            String path=x.getRequestURI().getPath();
            Map<String,String>b=parse(read(x.getRequestBody()));
            Map<String,String>query=query(x.getRequestURI().getRawQuery());
            Map<String,Object>out=new LinkedHashMap<>();
            if(path.equals("/api/create")) {
                String n=clean(b.get("name"));
                need(!n.isBlank(),"Escribe tu nombre.");
                String c;
                do {
                    c=""+String.format("%06d",new Random().nextInt(1000000));

                }
                while(ROOMS.containsKey(c));
                boolean solo=Boolean.parseBoolean(b.getOrDefault("solo","false"));
                Room r=new Room(c,n,solo);
                ROOMS.put(c,r);
                out.put("room",c);
                out.put("token",r.tokens[0]);

            }
            else if(path.equals("/api/join")) {
                String c=b.get("room");
                Room r=room(c);
                synchronized(r) {
                    need(!r.solo,"Esta partida es individual y no admite otro jugador.");
                    need(r.names[1]==null,"La sala ya está completa.");
                    String n=clean(b.get("name"));
                    need(!n.isBlank(),"Escribe tu nombre.");
                    r.names[1]=n;
                    r.tokens[1]=UUID.randomUUID().toString();
                    r.message=n+" se unió.";
                    out.put("room",c);
                    out.put("token",r.tokens[1]);

                }

            }
            else {
                String c=b.getOrDefault("room",query.get("room")),t=b.getOrDefault("token",query.get("token"));
                Room r=room(c);
                synchronized(r) {
                    int p=r.player(t);
                    need(p>=0,"Sesión inválida.");
                    switch(path) {
                        case "/api/state":break;
                        case "/api/start":r.start(p);
                        break;
                        case "/api/select":r.select(p,Integer.parseInt(b.get("cat")),Integer.parseInt(b.get("level")));
                        break;
                        case "/api/answer":r.answer(p,Integer.parseInt(b.get("answer")));
                        break;
                        case "/api/challenge":r.challenge(p,Boolean.parseBoolean(b.get("accept")));
                        break;
                        case "/api/restart":r.restart(p);
                        break;
                        default:throw new IllegalArgumentException("Ruta no encontrada.");

                    }
                    out=r.state(p);

                }

            }
            send(x,200,json(out));

        }
        catch(Exception e) {
            send(x,400,json(Map.of("error",e.getMessage()==null?"Error":e.getMessage())));

        }

    }

    
    static void web(HttpExchange x) throws IOException {
        String p = x.getRequestURI().getPath();

        // Redirigir a la página principal
        if (p.equals("/JeopardyKB")) {
            x.getResponseHeaders().set("Location", "/JeopardyKB/");
            x.sendResponseHeaders(302, -1);
            x.close();
            return;
        }

        // Eliminar el prefijo JeopardyKB
        if (p.startsWith("/JeopardyKB/")) {
            p = p.substring("/JeopardyKB".length());
        }

        if (p.equals("/") || p.isEmpty()) {
            p = "/index.html";
        }

        Path root = Paths.get("src/main/resources/web").toAbsolutePath().normalize();
        Path f = root.resolve(p.substring(1)).normalize();

        if (!f.startsWith(root) || !Files.isRegularFile(f)) {
            sendText(x, 404, "No encontrado");
            return;
        }

        String n = f.getFileName().toString();
        String type = n.endsWith(".css") ? "text/css"
                : n.endsWith(".js") ? "application/javascript"
                : "text/html";

        byte[] d = Files.readAllBytes(f);

        x.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
        x.sendResponseHeaders(200, d.length);

        try (OutputStream o = x.getResponseBody()) {
            o.write(d);
        }
    }


     static Room room(String c) {
        Room r=ROOMS.get(c);
        need(r!=null,"Sala no encontrada.");
        return r;

    }
    static void need(boolean b,String s) {
        if(!b)throw new IllegalArgumentException(s);

    }
    static String clean(String s) {
        if(s==null)return"";
        s=s.replaceAll("[<>]","").trim();
        return s.substring(0,Math.min(24,s.length()));

    }
    static String read(InputStream i)throws IOException {
        return new String(i.readAllBytes(),StandardCharsets.UTF_8);

    }
    static void cors(HttpExchange x) {
        x.getResponseHeaders().set("Access-Control-Allow-Origin","*");
        x.getResponseHeaders().set("Access-Control-Allow-Headers","Content-Type");
        x.getResponseHeaders().set("Access-Control-Allow-Methods","GET,POST,OPTIONS");

    }

     static Map<String,String> parse(String s) {
        Map<String,String>m=new HashMap<>();
        Matcher z=Pattern.compile("\\\"([^\\\"]+)\\\"\\s*:\\s*(?:\\\"((?:\\\\.|[^\\\"])*)\\\"|([^,}]+))").matcher(s);
        while(z.find())m.put(z.group(1),z.group(2)!=null?z.group(2).replace("\\\"","\""):z.group(3).trim());
        return m;

    }

     static Map<String,String> query(String s) {
        Map<String,String>m=new HashMap<>();
        if(s!=null)for(String p:s.split("&")) {
            String[]a=p.split("=",2);
            try {
                m.put(URLDecoder.decode(a[0],"UTF-8"),a.length>1?URLDecoder.decode(a[1],"UTF-8"):"");

            }
            catch(Exception e) {

            }

        }
        return m;

    }

     static String json(Object o) {
        if(o==null)return "null";
        if(o instanceof String v)return "\""+v.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r")+"\"";
        if(o instanceof Number||o instanceof Boolean)return o.toString();
        if(o instanceof Map<?,?>m) {
            List<String>a=new ArrayList<>();
            m.forEach((k,v)->a.add(json(k.toString())+":"+json(v)));
            return "{"+String.join(",",a)+"}";

        }
        if(o instanceof Iterable<?>it) {
            List<String>a=new ArrayList<>();
            it.forEach(v->a.add(json(v)));
            return "["+String.join(",",a)+"]";

        }
        if(o.getClass().isArray()) {
            List<String>a=new ArrayList<>();
            for(int i=0;
            i<java.lang.reflect.Array.getLength(o);
            i++)a.add(json(java.lang.reflect.Array.get(o,i)));
            return "["+String.join(",",a)+"]";

        }
        return json(o.toString());

    }

     static void send(HttpExchange x,int c,String s)throws IOException {
        byte[]d=s.getBytes(StandardCharsets.UTF_8);
        x.getResponseHeaders().set("Content-Type","application/json; charset=UTF-8");
        x.getResponseHeaders().set("Cache-Control","no-store");
        x.sendResponseHeaders(c,d.length);
        try(OutputStream o=x.getResponseBody()) {
            o.write(d);

        }
    }

     static void sendText(HttpExchange x,int c,String s)throws IOException {
        byte[]d=s.getBytes(StandardCharsets.UTF_8);
        x.sendResponseHeaders(c,d.length);
        try(OutputStream o=x.getResponseBody()) {
            o.write(d);
        }
    }
}