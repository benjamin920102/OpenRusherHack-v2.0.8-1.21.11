package rebuild.org.rusherhack.client.impl.events.game.render;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/events/game/render/ViewTransformEvent.class
public final class ViewTransformEventDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/events/game/render/ViewTransformEvent", null, "org/rusherhack/client/impl/events/game/render/GameEvent3", null);

classWriter.visitSource("\u016d.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/events/game/render/GameEvent3");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/events/game/render/GameEvent3", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
