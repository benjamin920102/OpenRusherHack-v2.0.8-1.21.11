import java.io.*;
import jdk.internal.org.objectweb.asm.*;
import jdk.internal.org.objectweb.asm.util.*;
public final class AsmSupport {
 private static final class SafeASMifier extends ASMifier {
  SafeASMifier(){this("classWriter",0);} SafeASMifier(String name,int id){super(Opcodes.ASM9,name,id);}
  @Override protected ASMifier createASMifier(String name,int id){return new SafeASMifier(name,id);}
  @Override public void visitParameter(String name,int access){if(name!=null){super.visitParameter(name,access);return;}text.add(this.name+".visitParameter(null, "+access+");\n");}
 }
 public static String dump(byte[] bytes){var out=new StringWriter();var writer=new PrintWriter(out);new ClassReader(bytes).accept(new TraceClassVisitor(null,new SafeASMifier(),writer),0);writer.flush();return out.toString().replace("\r\n","\n");}
 public static String sha256(byte[] bytes)throws Exception{return java.util.HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(bytes));}
}
