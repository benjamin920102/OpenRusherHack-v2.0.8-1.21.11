package rebuild.org.rusherhack.client.api.events.render;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/events/render/EventRenderEntity$Armor.class
public final class EventRenderEntity$ArmorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/api/events/render/EventRenderEntity$Armor", null, "org/rusherhack/core/event/type/EventCancellable", null);

classWriter.visitSource("EventRenderEntity.java", null);

classWriter.visitNestHost("org/rusherhack/client/api/events/render/EventRenderEntity");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(217, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/core/event/type/EventCancellable", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
