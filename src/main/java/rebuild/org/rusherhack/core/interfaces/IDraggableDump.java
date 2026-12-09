package rebuild.org.rusherhack.core.interfaces;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/interfaces/IDraggable.class
public final class IDraggableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/interfaces/IDraggable", null, "java/lang/Object", new String[] { "org/rusherhack/core/interfaces/IClickable" });

classWriter.visitSource("IDraggable.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "mouseMoved", "(DD)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isDragging", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
