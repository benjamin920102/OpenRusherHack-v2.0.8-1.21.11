package rebuild.org.rusherhack.mixin.duck;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/mixin/duck/ExtBlockEntityRenderState.class
public final class ExtBlockEntityRenderStateDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/mixin/duck/ExtBlockEntityRenderState", null, "java/lang/Object", null);

classWriter.visitSource("ExtBlockEntityRenderState.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$setBlockEntityPos", "(Lnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$getPartialTick", "()F", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$getBlockEntityPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$setPartialTick", "(F)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
