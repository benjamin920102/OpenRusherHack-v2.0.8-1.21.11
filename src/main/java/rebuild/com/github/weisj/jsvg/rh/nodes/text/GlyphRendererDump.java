package rebuild.com.github.weisj.jsvg.rh.nodes.text;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer.class
public final class GlyphRendererDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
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
classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", null, "java/lang/Object", null);
classWriter.visitSource("GlyphRenderer.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun", "Metrics", ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapePaintContext", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "PaintShape", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapeMarkerInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "Accessor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "com/github/weisj/jsvg/rh/renderer/output/Output", "SafeState", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun", "PaintableEmoji", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("java/awt/geom/Path2D$Float", "java/awt/geom/Path2D", "Float", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("java/awt/geom/Point2D$Float", "java/awt/geom/Point2D", "Float", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "Double", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEBUG", "Z", null, new Integer(0));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "prepareGlyphRun", "(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "layoutGlyphRun", "(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "completeGlyphRunMetrics", "Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "metrics", "()Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "union", "(Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentGlyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(59, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentRenderContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("segment", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("textOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("glyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;", null, label1, label5, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "renderGlyphRun", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Ljava/util/Set;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;)V", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Ljava/util/Set<Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;>;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;)V", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentRenderContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "$assertionsDisabled", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(67, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/renderer/RenderContext"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentGlyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(68, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "$assertionsDisabled", "Z");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNONNULL, label4);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(70, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/GlyphRun"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "metrics", "()Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(74, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "stroke", "(F)Ljava/awt/Stroke;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(77, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "<init>", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/Set;Ljava/awt/Stroke;Ljava/awt/geom/AffineTransform;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(79, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "shape", "()Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "paintBounds", "Ljava/awt/geom/Rectangle2D;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "<init>", "(Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitInsn(ACONST_NULL);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(77, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderWithPaintOrder", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;ZLcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(83, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "font", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", true);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(84, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "safeState", "()Lcom/github/weisj/jsvg/rh/renderer/output/Output$SafeState;", true);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(85, label11);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "emojis", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 11, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "java/util/Set", "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "java/awt/Stroke", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji");
methodVisitor.visitVarInsn(ASTORE, 11);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(86, label14);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "render", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(87, label15);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "restore", "()V", true);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(88, label16);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(91, label13);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentRenderContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(92, label17);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "currentGlyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(93, label18);
methodVisitor.visitInsn(RETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("emoji", "Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji;", null, label14, label16, 11);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", null, label0, label19, 1);
methodVisitor.visitLocalVariable("vectorEffects", "Ljava/util/Set;", "Ljava/util/Set<Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;>;", label0, label19, 2);
methodVisitor.visitLocalVariable("segment", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label19, 3);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label1, label19, 4);
methodVisitor.visitLocalVariable("glyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;", null, label3, label19, 5);
methodVisitor.visitLocalVariable("metrics", "Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;", null, label5, label19, 6);
methodVisitor.visitLocalVariable("stroke", "Ljava/awt/Stroke;", null, label6, label19, 7);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label10, label19, 8);
methodVisitor.visitLocalVariable("safeState", "Lcom/github/weisj/jsvg/rh/renderer/output/Output$SafeState;", null, label11, label19, 9);
methodVisitor.visitMaxs(9, 12);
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
methodVisitor = classWriter.visitMethod(ACC_STATIC, "layoutGlyphRun", "(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;", null, null);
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
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(98, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "isSegmentVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", false);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(100, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "fontRenderContext", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(101, label3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", "letterSpacing", "()Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(103, label4);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Path2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Path2D$Float", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(104, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "currentLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(105, label6);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(107, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "isLastSegmentInParent", "()Z", false);
methodVisitor.visitVarInsn(ISTORE, 12);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(108, label8);
methodVisitor.visitVarInsn(ILOAD, 12);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "advancement", "()Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement", "shouldSkipLastSpacing", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label9);
methodVisitor.visitInsn(ICONST_1);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 13, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/TextOutput", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", Opcodes.FLOAT, "java/awt/geom/Path2D", "java/awt/geom/Point2D$Float", "java/util/List", Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 13);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(110, label11);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/TextOutput", "glyphRunBreak", "()V", true);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(112, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "codepoints", "()Ljava/util/List;", false);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(113, label13);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 15);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "size", "()I", true);
methodVisitor.visitVarInsn(ISTORE, 16);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitFrame(Opcodes.F_FULL, 17, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/TextOutput", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", Opcodes.FLOAT, "java/awt/geom/Path2D", "java/awt/geom/Point2D$Float", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 16);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(114, label17);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/String");
methodVisitor.visitVarInsn(ASTORE, 17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(116, label18);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
Label label19 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label19);
methodVisitor.visitInsn(ICONST_1);
Label label20 = new Label();
methodVisitor.visitJumpInsn(GOTO, label20);
methodVisitor.visitLabel(label19);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/lang/String"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label20);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 18);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(118, label21);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "codepointGlyph", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/nodes/text/Glyph;", true);
methodVisitor.visitVarInsn(ASTORE, 19);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(120, label22);
methodVisitor.visitVarInsn(ILOAD, 15);
Label label23 = new Label();
methodVisitor.visitJumpInsn(IFLE, label23);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "isCurrentGlyphAutoLayout", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label23);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(121, label24);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/TextOutput", "glyphRunBreak", "()V", true);
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(124, label23);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/text/Glyph"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "advance", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;Lcom/github/weisj/jsvg/rh/nodes/text/Glyph;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitVarInsn(ASTORE, 20);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(126, label25);
methodVisitor.visitVarInsn(ILOAD, 18);
Label label26 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label26);
methodVisitor.visitVarInsn(ILOAD, 13);
methodVisitor.visitJumpInsn(IFEQ, label26);
methodVisitor.visitInsn(ICONST_1);
Label label27 = new Label();
methodVisitor.visitJumpInsn(GOTO, label27);
methodVisitor.visitLabel(label26);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/geom/AffineTransform"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label27);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 21);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(127, label28);
methodVisitor.visitVarInsn(ILOAD, 21);
Label label29 = new Label();
methodVisitor.visitJumpInsn(IFNE, label29);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "advanceSpacing", "(F)V", false);
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(129, label29);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 5);
Label label30 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label30);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "shouldRenderCurrentGlyph", "()Z", false);
Label label31 = new Label();
methodVisitor.visitJumpInsn(IFNE, label31);
methodVisitor.visitJumpInsn(GOTO, label30);
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(132, label31);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 20);
Label label32 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label32);
methodVisitor.visitJumpInsn(GOTO, label16);
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(134, label32);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/Glyph", "isRendered", "()Z", false);
Label label33 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label33);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(135, label34);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "computeBaselineOffset", "(Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 22);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(136, label35);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(FLOAD, 22);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "translate", "(DD)V", false);
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(138, label36);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph");
Label label37 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label37);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(139, label38);
methodVisitor.visitVarInsn(ALOAD, 11);
Label label39 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label39);
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(140, label40);
methodVisitor.visitTypeInsn(NEW, "java/util/ArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 11);
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(142, label39);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.FLOAT}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph");
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/AffineTransform");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/AffineTransform", "<init>", "(Ljava/awt/geom/AffineTransform;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;Ljava/awt/geom/AffineTransform;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitJumpInsn(GOTO, label33);
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(146, label37);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/Glyph", "glyphOutline", "()Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ASTORE, 23);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(147, label41);
methodVisitor.visitVarInsn(ALOAD, 23);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ShapeUtil", "transformShape", "(Ljava/awt/Shape;Ljava/awt/geom/AffineTransform;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ASTORE, 24);
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(148, label42);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 24);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "append", "(Ljava/awt/Shape;Z)V", false);
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(157, label33);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/TextOutput", "codepoint", "(Ljava/lang/String;Ljava/awt/geom/AffineTransform;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", true);
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(113, label30);
methodVisitor.visitFrame(Opcodes.F_FULL, 17, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/TextOutput", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", Opcodes.FLOAT, "java/awt/geom/Path2D", "java/awt/geom/Point2D$Float", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitIincInsn(15, 1);
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(160, label16);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 15);
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(161, label43);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "currentLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 16);
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(162, label44);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Rectangle2D$Double");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 15);
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(163, label45);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getY", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 15);
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(164, label46);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getHeight", "()D", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Rectangle2D$Double", "<init>", "(DDDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 17);
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(165, label47);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "<init>", "(Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;)V", false);
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(167, label48);
methodVisitor.visitVarInsn(ALOAD, 11);
Label label49 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label49);
methodVisitor.visitVarInsn(ALOAD, 11);
Label label50 = new Label();
methodVisitor.visitJumpInsn(GOTO, label50);
methodVisitor.visitLabel(label49);
methodVisitor.visitFrame(Opcodes.F_FULL, 18, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/TextOutput", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", Opcodes.FLOAT, "java/awt/geom/Path2D", "java/awt/geom/Point2D$Float", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "java/util/List", "java/awt/geom/Rectangle2D", "java/awt/geom/Point2D$Float", "java/awt/geom/Rectangle2D"}, 4, new Object[] {label47, label47, "java/awt/geom/Path2D", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
methodVisitor.visitLabel(label50);
methodVisitor.visitFrame(Opcodes.F_FULL, 18, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/StringTextSegment", "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/TextOutput", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", Opcodes.FLOAT, "java/awt/geom/Path2D", "java/awt/geom/Point2D$Float", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "java/util/List", "java/awt/geom/Rectangle2D", "java/awt/geom/Point2D$Float", "java/awt/geom/Rectangle2D"}, 5, new Object[] {label47, label47, "java/awt/geom/Path2D", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics", "java/util/List"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphRun", "<init>", "(Ljava/awt/Shape;Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$Metrics;Ljava/util/List;)V", false);
Label label51 = new Label();
methodVisitor.visitLabel(label51);
methodVisitor.visitLineNumber(165, label51);
methodVisitor.visitInsn(ARETURN);
Label label52 = new Label();
methodVisitor.visitLabel(label52);
methodVisitor.visitLocalVariable("glyphOutline", "Ljava/awt/Shape;", null, label41, label33, 23);
methodVisitor.visitLocalVariable("renderPath", "Ljava/awt/Shape;", null, label42, label33, 24);
methodVisitor.visitLocalVariable("baselineOffset", "F", null, label35, label33, 22);
methodVisitor.visitLocalVariable("codepoint", "Ljava/lang/String;", null, label18, label30, 17);
methodVisitor.visitLocalVariable("lastCodepoint", "Z", null, label21, label30, 18);
methodVisitor.visitLocalVariable("glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/Glyph;", null, label22, label30, 19);
methodVisitor.visitLocalVariable("glyphTransform", "Ljava/awt/geom/AffineTransform;", null, label25, label30, 20);
methodVisitor.visitLocalVariable("skipSpacing", "Z", null, label28, label30, 21);
methodVisitor.visitLocalVariable("i", "I", null, label14, label16, 15);
methodVisitor.visitLocalVariable("count", "I", null, label15, label16, 16);
methodVisitor.visitLocalVariable("segment", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label52, 0);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label52, 1);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label52, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label52, 3);
methodVisitor.visitLocalVariable("textOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;", null, label0, label52, 4);
methodVisitor.visitLocalVariable("segmentVisible", "Z", null, label1, label52, 5);
methodVisitor.visitLocalVariable("measure", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label2, label52, 6);
methodVisitor.visitLocalVariable("fontRenderContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext;", null, label3, label52, 7);
methodVisitor.visitLocalVariable("letterSpacing", "F", null, label4, label52, 8);
methodVisitor.visitLocalVariable("glyphPath", "Ljava/awt/geom/Path2D;", null, label5, label52, 9);
methodVisitor.visitLocalVariable("layoutStart", "Ljava/awt/geom/Point2D$Float;", null, label6, label52, 10);
methodVisitor.visitLocalVariable("emojis", "Ljava/util/List;", "Ljava/util/List<Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji;>;", label7, label52, 11);
methodVisitor.visitLocalVariable("isLastSegment", "Z", null, label8, label52, 12);
methodVisitor.visitLocalVariable("shouldSkipLastSpacing", "Z", null, label11, label52, 13);
methodVisitor.visitLocalVariable("codepoints", "Ljava/util/List;", "Ljava/util/List<Ljava/lang/String;>;", label13, label52, 14);
methodVisitor.visitLocalVariable("paintBounds", "Ljava/awt/geom/Rectangle2D;", null, label43, label52, 15);
methodVisitor.visitLocalVariable("layoutEnd", "Ljava/awt/geom/Point2D$Float;", null, label44, label52, 16);
methodVisitor.visitLocalVariable("layoutBounds", "Ljava/awt/geom/Rectangle2D;", null, label47, label52, 17);
methodVisitor.visitMaxs(10, 25);
methodVisitor.visitEnd();
}
}
}
private static final class Part2 implements Opcodes {
final ClassWriter classWriter;
Part2(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "computeBaselineOffset", "(Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext;)F", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer$1", "$SwitchMap$com$github$weisj$jsvg$attributes$text$DominantBaseline", "[I");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext", "dominantBaseline", "()Lcom/github/weisj/jsvg/rh/attributes/text/DominantBaseline;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/text/DominantBaseline", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
Label label6 = new Label();
Label label7 = new Label();
methodVisitor.visitTableSwitchInsn(1, 11, label1, new Label[] { label1, label1, label2, label3, label4, label5, label6, label6, label6, label7, label7 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(176, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "romanBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(178, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "hangingBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(180, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "centerBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(182, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "middleBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(184, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "mathematicalBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(188, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "textUnderBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(191, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "textOverBaseline", "()F", true);
methodVisitor.visitInsn(FRETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("fontRenderContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/FontRenderContext;", null, label0, label8, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRenderer;"));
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
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "$assertionsDisabled", "Z");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
