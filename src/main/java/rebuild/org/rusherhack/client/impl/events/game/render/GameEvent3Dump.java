package rebuild.org.rusherhack.client.impl.events.game.render;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/events/game/render/GameEvent3.class
public final class GameEvent3Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/rusherhack/client/impl/events/game/render/GameEvent3", null, "org/rusherhack/core/event/type/EventCancellable", null);

classWriter.visitSource("\u03b6.java", null);

classWriter.visitNestMember("org/rusherhack/client/impl/events/game/render/ViewTransformEvent");

classWriter.visitNestMember("org/rusherhack/client/impl/events/game/render/ViewTransformEvent2");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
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
