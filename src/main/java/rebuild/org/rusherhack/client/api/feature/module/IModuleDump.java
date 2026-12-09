package rebuild.org.rusherhack.client.api.feature.module;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/feature/module/IModule.class
public final class IModuleDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/feature/module/IModule", null, "java/lang/Object", new String[] { "org/rusherhack/core/feature/IFeatureConfigurable", "org/rusherhack/core/notification/INotifiable", "org/rusherhack/core/interfaces/IHideable", "org/rusherhack/core/serialize/JsonSerializable" });

classWriter.visitSource("IModule.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getMetadata", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitLdcInsn("");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "setDrawn", "(Z)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isDrawn", "()Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getCategory", "()Lorg/rusherhack/client/api/feature/module/ModuleCategory;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
