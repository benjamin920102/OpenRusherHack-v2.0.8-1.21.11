package rebuild.org.rusherhack.client.api.system;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/Colors.class
public final class ColorsDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/Colors", null, "java/lang/Object", null);

classWriter.visitSource("Colors.java", null);

classWriter.visitNestMember("org/rusherhack/client/api/system/Colors$ColorMode");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "primaryColor", "()Lorg/rusherhack/client/api/setting/ColorSetting;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getRainbowColor", "(Lorg/rusherhack/client/api/setting/ColorSetting;I)I", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getBlockEntityColor", "(Lnet/minecraft/class_2586;Lorg/rusherhack/client/api/system/Colors$ColorMode;)Ljava/awt/Color;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getEntityColor", "(Lnet/minecraft/class_1297;Lorg/rusherhack/client/api/system/Colors$ColorMode;)Ljava/awt/Color;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
