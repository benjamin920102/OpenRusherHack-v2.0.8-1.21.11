package rebuild.org.rusherhack.client.impl.events.game.render;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/events/game/render/SpawnItemParticlesEvent.class
public final class SpawnItemParticlesEventDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/events/game/render/SpawnItemParticlesEvent", null, "org/rusherhack/client/impl/events/game/render/GameEvent2", null);

classWriter.visitSource("\u015e.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/events/game/render/GameEvent2");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/events/game/render/GameEvent2", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
