package rebuild.org.rusherhack.client.api.system;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/Fonts.class
public final class FontsDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/Fonts", null, "java/lang/Object", null);

classWriter.visitSource("Fonts.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getClickGuiFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getVanillaFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWindowFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getHudFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getCustomFontRenderer", "()Lorg/rusherhack/client/api/render/font/IFontRenderer;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
