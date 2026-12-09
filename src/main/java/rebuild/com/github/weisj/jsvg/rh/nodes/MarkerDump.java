package rebuild.com.github.weisj.jsvg.rh.nodes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/Marker.class
public final class MarkerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/Marker", null, "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", null);
classWriter.visitSource("Marker.java", null);
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Container");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("categories");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Animation");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Descriptive");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Shape");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Structural");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Gradient");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Anchor;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/ClipPath;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Image;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Mask;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Pattern;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Style;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/text/Text;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/View;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("java/awt/geom/Point2D$Float", "java/awt/geom/Point2D", "Float", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "Accessor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "marker");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "refX", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "refY", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "orientation", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerUnits", "Lcom/github/weisj/jsvg/rh/attributes/MarkerUnitType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerHeight", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerWidth", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitLdcInsn("marker");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "orientation", "()Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "orientation", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "outerLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Point2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Point2D$Float", "<init>", "(FF)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "anchorLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(84, label0);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Point2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "refX", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "refY", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Point2D$Float", "<init>", "(FF)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "defaultOverflow", "()Lcom/github/weisj/jsvg/rh/attributes/Overflow;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Overflow", "Hidden", "Lcom/github/weisj/jsvg/rh/attributes/Overflow;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "size", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/view/FloatSize;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(95, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerUnits", "Lcom/github/weisj/jsvg/rh/attributes/MarkerUnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerUnitType", "StrokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/MarkerUnitType;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(96, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "strokeContext", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", true);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(97, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/Marker", "$assertionsDisabled", "Z");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNONNULL, label5);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(98, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/attributes/value/LengthValue"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", true);
methodVisitor.visitVarInsn(FSTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(99, label6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerWidth", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "raw", "()F", false);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerHeight", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "raw", "()F", false);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(FF)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(101, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerWidth", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerHeight", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(FF)V", false);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("strokeWidthLength", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, label4, label2, 3);
methodVisitor.visitLocalVariable("strokeWidth", "F", null, label6, label2, 4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("measure", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label1, label7, 2);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("refX");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getHorizontalReferenceLengthFromKey", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "refX", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("refY");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getVerticalReferenceLengthFromKey", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "refY", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(111, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("orient");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "parser", "()Lcom/github/weisj/jsvg/rh/parser/impl/AttributeParser;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation", "parse", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeParser;)Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "orientation", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(113, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("markerUnits");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerUnitType", "StrokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/MarkerUnitType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/MarkerUnitType");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerUnits", "Lcom/github/weisj/jsvg/rh/attributes/MarkerUnitType;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(114, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("markerWidth");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitLdcInsn(new Float("3.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerWidth", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(115, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("markerHeight");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitLdcInsn(new Float("3.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Marker", "markerHeight", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(116, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label8, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "requiresInstantiation", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "inheritAttributes", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "desiredAssertionStatus", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/Marker", "$assertionsDisabled", "Z");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
