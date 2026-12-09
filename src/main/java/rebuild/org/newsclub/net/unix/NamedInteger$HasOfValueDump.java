package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/NamedInteger$HasOfValue.class
public final class NamedInteger$HasOfValueDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/NamedInteger$HasOfValue", null, "java/lang/Object", null);

classWriter.visitSource("NamedInteger.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/NamedInteger$HasOfValue", "org/newsclub/net/unix/NamedInteger", "HasOfValue", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
