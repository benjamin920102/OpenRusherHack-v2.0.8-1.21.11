package rebuild.com.github.weisj.jsvg.rh.animation.interpolation;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/animation/interpolation/package-info.class
public final class package_002dinfoDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_ABSTRACT | ACC_INTERFACE | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/animation/interpolation/package-info", null, "java/lang/Object", null);

classWriter.visitSource("package-info.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/osgi/annotation/bundle/Export;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("attribute");
annotationVisitor1.visit(null, "x-internal");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("LaQute/bnd/annotation/jpms/ExportTo;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, "com.github.weisj.jsvg.rh.javafx");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
