package rebuild.org.rusherhack.client.api.system;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/IRusherHackRegistry.class
public final class IRusherHackRegistryDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/IRusherHackRegistry", null, "java/lang/Object", null);

classWriter.visitSource("IRusherHackRegistry.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "get", "(Ljava/lang/String;)Lorg/rusherhack/core/interfaces/IReferenceable;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "register", "(Lorg/rusherhack/core/interfaces/IReferenceable;)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
