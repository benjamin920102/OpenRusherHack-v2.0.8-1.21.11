package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/NamedIntegerBitmask$Constructor.class
public final class NamedIntegerBitmask$ConstructorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/NamedIntegerBitmask$Constructor", "<T:Lorg/newsclub/net/unix/NamedIntegerBitmask<TT;>;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("NamedIntegerBitmask.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/NamedIntegerBitmask$Constructor", "org/newsclub/net/unix/NamedIntegerBitmask", "Constructor", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "newInstance", "(Ljava/lang/String;I)Lorg/newsclub/net/unix/NamedIntegerBitmask;", "(Ljava/lang/String;I)TT;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/eclipse/jdt/annotation/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
