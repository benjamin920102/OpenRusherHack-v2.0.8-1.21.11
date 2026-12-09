package rebuild.org.rusherhack.core.interfaces;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/interfaces/IHoverable.class
public final class IHoverableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/interfaces/IHoverable", null, "java/lang/Object", null);

classWriter.visitSource("IHoverable.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isHovered", "(DD)Z", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
