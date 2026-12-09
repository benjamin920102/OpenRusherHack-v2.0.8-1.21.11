package rebuild.org.rusherhack.client.impl.events.game;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/events/game/DamageBlockEvent.class
public final class DamageBlockEventDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/events/game/DamageBlockEvent", null, "org/rusherhack/client/impl/events/game/GameEvent", null);

classWriter.visitSource("\u023a.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/events/game/GameEvent");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getStage", "()Lorg/rusherhack/core/event/stage/Stage;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/events/game/GameEvent", "getStage", "()Lorg/rusherhack/core/event/stage/Stage;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/events/game/GameEvent", "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(71, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
