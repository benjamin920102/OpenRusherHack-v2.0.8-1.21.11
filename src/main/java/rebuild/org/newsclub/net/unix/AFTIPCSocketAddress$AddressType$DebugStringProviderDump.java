package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFTIPCSocketAddress$AddressType$DebugStringProvider.class
public final class AFTIPCSocketAddress$AddressType$DebugStringProviderDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/AFTIPCSocketAddress$AddressType$DebugStringProvider", null, "java/lang/Object", new String[] { "java/io/Serializable" });

classWriter.visitSource("AFTIPCSocketAddress.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/AFTIPCSocketAddress$AddressType", "org/newsclub/net/unix/AFTIPCSocketAddress", "AddressType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/newsclub/net/unix/AFTIPCSocketAddress$AddressType$DebugStringProvider", "org/newsclub/net/unix/AFTIPCSocketAddress$AddressType", "DebugStringProvider", ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "toDebugString", "(III)Ljava/lang/String;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
