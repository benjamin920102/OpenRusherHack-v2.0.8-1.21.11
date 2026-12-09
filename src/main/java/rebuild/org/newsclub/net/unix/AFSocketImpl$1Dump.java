package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketImpl$1.class
public final class AFSocketImpl$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "org/newsclub/net/unix/AFSocketImpl$1", null, "java/lang/Object", null);

classWriter.visitSource("AFSocketImpl.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/AFSocketImpl", null, null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketImpl$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
