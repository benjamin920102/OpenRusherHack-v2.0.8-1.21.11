package rebuild.org.rusherhack.client.api.events.internal;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/events/internal/EventRusherHack$PostInit.class
public final class EventRusherHack$PostInitDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/api/events/internal/EventRusherHack$PostInit", null, "org/rusherhack/client/api/events/internal/EventRusherHack", null);

classWriter.visitSource("EventRusherHack.java", null);

classWriter.visitNestHost("org/rusherhack/client/api/events/internal/EventRusherHack");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/api/events/internal/EventRusherHack", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
