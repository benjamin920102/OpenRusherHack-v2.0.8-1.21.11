package rebuild.org.rusherhack.client.api.accessors.render;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/accessors/render/IMixinLevelRenderer.class
public final class IMixinLevelRendererDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/accessors/render/IMixinLevelRenderer", null, "java/lang/Object", null);

classWriter.visitSource("IMixinLevelRenderer.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_761;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getDestroyingBlocks", "()Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", "()Lit/unimi/dsi/fastutil/ints/Int2ObjectMap<Lnet/minecraft/class_3191;>;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/gen/Accessor;", true);
annotationVisitor0.visit("value", "destroyingBlocks");
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
