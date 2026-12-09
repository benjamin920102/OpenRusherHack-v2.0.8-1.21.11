package rebuild.org.rusherhack.mixin.duck;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/mixin/duck/ExtRenderPipeline.class
public final class ExtRenderPipelineDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/mixin/duck/ExtRenderPipeline", null, "java/lang/Object", null);

classWriter.visitSource("ExtRenderPipeline.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$setLineSmooth", "(Z)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "rusherhack$getLineSmooth", "()Z", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
