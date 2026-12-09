package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/NamedInteger$UndefinedValueConstructor.class
public final class NamedInteger$UndefinedValueConstructorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/NamedInteger$UndefinedValueConstructor", "<T:Lorg/newsclub/net/unix/NamedInteger;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("NamedInteger.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/NamedInteger$UndefinedValueConstructor", "org/newsclub/net/unix/NamedInteger", "UndefinedValueConstructor", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "newInstance", "(I)Lorg/newsclub/net/unix/NamedInteger;", "(I)TT;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
