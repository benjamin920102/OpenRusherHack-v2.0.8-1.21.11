package rebuild.org.rusherhack.core.feature;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/feature/IFeatureManager.class
public final class IFeatureManagerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/feature/IFeatureManager", "<T::Lorg/rusherhack/core/feature/IFeature;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("IFeatureManager.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getFeatures", "()Ljava/lang/Iterable;", "()Ljava/lang/Iterable<TT;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getFeature", "(Ljava/lang/String;)Ljava/util/Optional;", "(Ljava/lang/String;)Ljava/util/Optional<TT;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerFeature", "(Lorg/rusherhack/core/feature/IFeature;)V", "(TT;)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
