package rebuild.org.rusherhack.client.api.system;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/IFieldRegistry.class
public final class IFieldRegistryDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/IFieldRegistry", null, "java/lang/Object", null);

classWriter.visitSource("IFieldRegistry.java", null);

classWriter.visitNestMember("org/rusherhack/client/api/system/IFieldRegistry$Accessor");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "accessField", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "<T:Ljava/lang/Object;>(Ljava/lang/Object;Ljava/lang/String;)TT;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerField", "(Ljava/lang/Object;Ljava/lang/String;Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor;)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
