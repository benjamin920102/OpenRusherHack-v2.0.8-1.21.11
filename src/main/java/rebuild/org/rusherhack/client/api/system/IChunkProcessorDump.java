package rebuild.org.rusherhack.client.api.system;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/IChunkProcessor.class
public final class IChunkProcessorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/IChunkProcessor", null, "java/lang/Object", null);

classWriter.visitSource("IChunkProcessor.java", null);

classWriter.visitNestMember("org/rusherhack/client/api/system/IChunkProcessor$Processee");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "reloadChunks", "()V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerProcessee", "(Lorg/rusherhack/client/api/system/IChunkProcessor$Processee;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "scanChunk", "(Lnet/minecraft/class_1923;Ljava/util/function/Predicate;Ljava/util/function/Consumer;)V", "(Lnet/minecraft/class_1923;Ljava/util/function/Predicate<Lnet/minecraft/class_2680;>;Ljava/util/function/Consumer<Ljava/util/HashMap<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;>;)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
