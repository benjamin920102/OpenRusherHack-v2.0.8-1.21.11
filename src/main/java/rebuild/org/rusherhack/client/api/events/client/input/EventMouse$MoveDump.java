package rebuild.org.rusherhack.client.api.events.client.input;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/events/client/input/EventMouse$Move.class
public final class EventMouse$MoveDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/api/events/client/input/EventMouse$Move", null, "org/rusherhack/client/api/events/client/input/EventMouse", null);

classWriter.visitSource("EventMouse.java", null);

classWriter.visitNestHost("org/rusherhack/client/api/events/client/input/EventMouse");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(DD)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/api/events/client/input/EventMouse", "<init>", "(DD)V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
